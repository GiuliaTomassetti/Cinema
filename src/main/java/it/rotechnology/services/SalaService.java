package it.rotechnology.services;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Sala;
import it.rotechnology.repositories.SalaRepository;

@Service
public class SalaService {

	private final SalaRepository salaRepository;

	public SalaService(SalaRepository salaRepository) {
		this.salaRepository = salaRepository;
	}

	public Sala create(String nome, Integer capienza) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome della sala obbligatorio");
		}
		if (capienza == null || capienza <= 0) {
			throw new IllegalArgumentException("La capienza deve essere maggiore di zero");
		}

		if (salaRepository.findByNome(nome).isPresent()) {
			throw new IllegalStateException("Sala già presente");
		}

		return salaRepository.save(new Sala(nome, capienza));
	}

	public Sala findById(Integer id) {
		return salaRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Sala non trovata"));
	}

	public Sala findByNome(String nome) {
		return salaRepository.findByNome(nome)
				.orElseThrow(() -> new IllegalArgumentException("Sala non trovata"));
	}

	public List<Sala> findAll() {
		return salaRepository.findAll();
	}

	public Sala update(Integer id, String nome, Integer capienza) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome della sala obbligatorio");
		}
		if (capienza == null || capienza <= 0) {
			throw new IllegalArgumentException("La capienza deve essere maggiore di zero");
		}

		Sala sala = findById(id);
		sala.setNome(nome);
		sala.setCapienza(capienza);

		return salaRepository.save(sala);
	}

	public void delete(Integer id) {
		Sala sala = findById(id);
		salaRepository.delete(sala);
	}

}