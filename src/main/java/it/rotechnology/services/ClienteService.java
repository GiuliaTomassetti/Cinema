package it.rotechnology.services;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import it.rotechnology.entities.Cliente;
import it.rotechnology.entities.Ruolo;
import it.rotechnology.entities.TipoRuolo;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.ConflictException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.ClienteRepository;
import it.rotechnology.repositories.RuoloRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;
	private final RuoloRepository ruoloRepository;
	private final PasswordEncoder passwordEncoder;

	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	public ClienteService(ClienteRepository clienteRepository, RuoloRepository ruoloRepository,
			PasswordEncoder passwordEncoder) {
		this.clienteRepository = clienteRepository;
		this.ruoloRepository = ruoloRepository;
		this.passwordEncoder = passwordEncoder;
	}

	private void validaCampi(String nome, String cognome, String email, Integer idDaEscludere) {
		if (nome == null || nome.isBlank()) {
			throw new BadRequestException("Nome del cliente obbligatorio");
		}
		if (cognome == null || cognome.isBlank()) {
			throw new BadRequestException("Cognome del cliente obbligatorio");
		}
		if (email == null || email.isBlank()) {
			throw new BadRequestException("Email del cliente obbligatoria");
		}
		if (!EMAIL_PATTERN.matcher(email).matches()) {
			throw new BadRequestException("Formato email non valido");
		}

		boolean emailUsataDaAltri = clienteRepository.findByEmail(email)
				.filter(c -> idDaEscludere == null || !c.getId().equals(idDaEscludere)).isPresent();
		if (emailUsataDaAltri) {
			throw new ConflictException("Email già registrata");
		}
	}

	public Cliente create(String nome, String cognome, String email, String telefono, String password) {
		validaCampi(nome, cognome, email, null);

		if (password == null || password.isBlank()) {
			throw new BadRequestException("Password obbligatoria");
		}

		Ruolo ruoloCliente = ruoloRepository.findByNome(TipoRuolo.CLIENTE)
				.orElseThrow(() -> new NotFoundException("Ruolo CLIENTE non trovato"));

		String passwordCodificata = passwordEncoder.encode(password);

		return clienteRepository.save(new Cliente(nome, cognome, email, telefono, passwordCodificata, ruoloCliente));
	}

	public Cliente findById(Integer id) {
		return clienteRepository.findById(id).orElseThrow(() -> new NotFoundException("Cliente non trovato"));
	}

	public List<Cliente> findByNomeAndCognome(String nome, String cognome) {
		return clienteRepository.findByNomeAndCognomeAllIgnoreCase(nome, cognome);
	}

	public Cliente findByEmail(String email) {
		return clienteRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("Email non trovata"));
	}

	public List<Cliente> findAll() {
		return clienteRepository.findAll();
	}

	public Cliente update(Integer id, String nome, String cognome, String email, String telefono) {
		Cliente cliente = findById(id);

		validaCampi(nome, cognome, email, id);

		cliente.setNome(nome);
		cliente.setCognome(cognome);
		cliente.setEmail(email);
		cliente.setTelefono(telefono);

		return clienteRepository.save(cliente);
	}

	public void delete(Integer id) {
		Cliente cliente = findById(id);
		clienteRepository.delete(cliente);
	}
}
