package it.rotechnology.services;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Genere;
import it.rotechnology.repositories.GenereRepository;

@Service
public class GenereService {

	private final GenereRepository genereRepository;

	public GenereService(GenereRepository genereRepository) {
		this.genereRepository = genereRepository;
	}

	public Genere create(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome del genere obbligatorio");
		}
		
		if (genereRepository.findByNome(nome).isPresent()) {
			throw new IllegalStateException("Genere già presente");
		}

		return genereRepository.save(new Genere(nome));
	}

	public Genere findById(Integer id) {
		return genereRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Genere non trovato"));
	}
	
	public Genere findByNome(String nome) {
		return genereRepository.findByNome(nome)
				.orElseThrow(() -> new IllegalArgumentException("Genere non trovato"));
	}
	
	public List<Genere> findAll() {
		return genereRepository.findAll();
	}
	
	public Genere update(Integer id, String nuovoNome) {
		if (nuovoNome == null || nuovoNome.isBlank()) {
			throw new IllegalArgumentException("Nome del genere obbligatorio");
		}
		
		Genere genere = findById(id);
		genere.setNome(nuovoNome);
		
		return genereRepository.save(genere);
	}
	
	public void delete(Integer id) {
		Genere genere = findById(id);
		genereRepository.delete(genere);
	}

}
