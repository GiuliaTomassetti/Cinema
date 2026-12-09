package it.rotechnology.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Film;
import it.rotechnology.entities.Genere;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.FilmRepository;

@Service
public class FilmService {

	private final FilmRepository filmRepository;
	private final GenereService genereService;

	public FilmService(FilmRepository filmRepository, GenereService genereService) {
		this.filmRepository = filmRepository;
		this.genereService = genereService;
	}

	private void validaCampi(String titolo, Integer durata) {
		if (titolo == null || titolo.isBlank()) {
			throw new BadRequestException("Titolo del film obbligatorio");
		}
		if (durata == null || durata <= 0) {
			throw new BadRequestException("La durata deve essere maggiore di zero");
		}
	}
	
	public Film create(String titolo, String descrizione, Integer durata, Integer annoUscita,
			String regista, Set<String> nomiGeneri) {
		
		validaCampi(titolo, durata);

		Set<Genere> generi = new HashSet<>();
		if (nomiGeneri != null) {
			for (String nome : nomiGeneri) {
				generi.add(genereService.findByNome(nome));
			}
		}

		Film film = new Film(titolo, descrizione, durata, annoUscita, regista, generi);
		return filmRepository.save(film);
	}

	public Film findById(Integer id) {
		return filmRepository.findById(id).orElseThrow(() -> new NotFoundException("Film non trovato"));
	}

	public List<Film> findByTitolo(String titolo) {
		return filmRepository.findByTitoloContainingIgnoreCase(titolo);
	}

	public List<Film> findByRegista(String regista) {
		return filmRepository.findByRegista(regista);
	}

	public List<Film> findByGenere(String nomeGenere) {
		Genere genere = genereService.findByNome(nomeGenere);
		return filmRepository.findByGeneriContaining(genere);
	}

	public List<Film> findAll() {
		return filmRepository.findAll();
	}
	
	public Film update(Integer id, String titolo, String descrizione, Integer durata, Integer annoUscita,
			String regista, Set<String> nomiGeneri) {
		
		validaCampi(titolo, durata);

		Set<Genere> generi = new HashSet<>();
		if (nomiGeneri != null) {
			for (String nome : nomiGeneri) {
				generi.add(genereService.findByNome(nome));
			}
		}

		Film film = findById(id);
		film.setTitolo(titolo);
		film.setDescrizione(descrizione);
		film.setDurata(durata);
		film.setAnnoUscita(annoUscita);
		film.setRegista(regista);
		film.setGeneri(generi);

		return filmRepository.save(film);
	}
	
	public void delete(Integer id) {
		Film film = findById(id);
		filmRepository.delete(film);
	}

}
