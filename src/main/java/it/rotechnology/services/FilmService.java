package it.rotechnology.services;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Film;
import it.rotechnology.entities.Genere;
import it.rotechnology.repositories.FilmRepository;

@Service
public class FilmService {

	private final FilmRepository filmRepository;
	private final GenereService genereService;

	public FilmService(FilmRepository filmRepository, GenereService genereService) {
		this.filmRepository = filmRepository;
		this.genereService = genereService;
	}

	public Film create(String titolo, String descrizione, Integer durata, Integer annoUscita,
			String regista) {
		
		if (titolo == null || titolo.isBlank()) {
			throw new IllegalArgumentException("Inserire il titolo del film");
		}
		
		if (durata == 0 || durata <= 0) {
			throw new IllegalArgumentException("La durata non può essere inferiore a zero");
		}
		
		return filmRepository.save(new Film(titolo, descrizione, durata, annoUscita, regista));
	}
	
	public Film findById(Integer id) {
		return filmRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Film non trovato"));
	}
	
	public List<Film> findByTitolo(String titolo) {
		return filmRepository.findByTitoloContainingIgnoreCase(titolo);
	}
	
	public List<Film> findByRegista(String regista){
		return filmRepository.findByRegista(regista);
	}

	public List<Film> findByGeneri(Integer idGenere){
		Genere genere = genereService.findById(idGenere);
		return filmRepository.findByGeneriContaining(genere);
	}
	
	public List<Film> findAll(){
		return filmRepository.findAll();
	}
	
}
