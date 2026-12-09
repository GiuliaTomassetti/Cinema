package it.rotechnology.services;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Cliente;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.ConflictException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;
	
	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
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
				.filter(c -> idDaEscludere == null || !c.getId().equals(idDaEscludere))
				.isPresent();
		if (emailUsataDaAltri) {
			throw new ConflictException("Email già registrata");
		}
	}
	
	public Cliente create(String nome, String cognome, String email, String telefono) {
		validaCampi(nome, cognome, email, null);
		return clienteRepository.save(new Cliente(nome, cognome, email, telefono));
	}
	
	public Cliente findById(Integer id) {
		return clienteRepository.findById(id).orElseThrow(
				() -> new NotFoundException("Cliente non trovato"));
	}
	
	public List<Cliente>findByNomeAndCognome(String nome, String cognome){
		return clienteRepository.findByNomeAndCognomeAllIgnoreCase(nome, cognome);
	}
	
	public Cliente findByEmail(String email){
		return clienteRepository.findByEmail(email).orElseThrow(
				() -> new NotFoundException("Email non trovata"));
	}
	
	public List<Cliente> findAll(){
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
