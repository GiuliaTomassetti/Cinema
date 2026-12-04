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
	
	private void validaNome(String nome, Integer idDaEscludere) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome del genere obbligatorio");
		}

		boolean nomeUsatoDaAltri = genereRepository.findByNome(nome)
				.filter(g -> idDaEscludere == null || !g.getId().equals(idDaEscludere))
				.isPresent();
		if (nomeUsatoDaAltri) {
			throw new IllegalStateException("Genere già presente");
		}
	}

	public Genere create(String nome) {
		validaNome(nome, null);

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
		Genere genere = findById(id);

		validaNome(nuovoNome, id);

		genere.setNome(nuovoNome);
		return genereRepository.save(genere);
	}
	
	public void delete(Integer id) {
		Genere genere = findById(id);
		genereRepository.delete(genere);
	}

}
