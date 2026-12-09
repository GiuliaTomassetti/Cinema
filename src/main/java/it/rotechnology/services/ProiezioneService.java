package it.rotechnology.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Film;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.entities.Sala;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.ConflictException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.ProiezioneRepository;

@Service
public class ProiezioneService {
	
	private final ProiezioneRepository proiezioneRepository;
	private final FilmService filmService;
	private final SalaService salaService;

	public ProiezioneService(ProiezioneRepository proiezioneRepository, FilmService filmService,
			SalaService salaService) {
		this.proiezioneRepository = proiezioneRepository;
		this.filmService = filmService;
		this.salaService = salaService;
	}

	private void validaCampi(LocalDateTime dataOra, BigDecimal prezzoBiglietto) {
		if (dataOra == null) {
			throw new BadRequestException("Data e ora obbligatorie");
		}
		if (prezzoBiglietto == null || prezzoBiglietto.compareTo(BigDecimal.ZERO) <= 0) {
			throw new BadRequestException("Il prezzo del biglietto deve essere maggiore di zero");
		}
	}
	
	private boolean salaOccupata(Sala sala, LocalDateTime inizio, Integer durataMinuti, Integer idDaEscludere) {
		LocalDateTime fine = inizio.plusMinutes(durataMinuti);

		return proiezioneRepository.findBySala(sala).stream()
				.filter(p -> idDaEscludere == null || !p.getId().equals(idDaEscludere))
				.anyMatch(p -> p.getDataOra().isBefore(fine)
						&& p.getDataOra().plusMinutes(p.getFilm().getDurata()).isAfter(inizio));
	}
	
	public Proiezione create(Integer idFilm, Integer idSala, LocalDateTime dataOra, BigDecimal prezzoBiglietto) {
		
		validaCampi(dataOra, prezzoBiglietto);

		Film film = filmService.findById(idFilm);
		Sala sala = salaService.findById(idSala);

		if (salaOccupata(sala, dataOra, film.getDurata(), null)) {
			throw new ConflictException("La sala è occupata");
		}

		return proiezioneRepository.save(new Proiezione(film, sala, dataOra, prezzoBiglietto));
	}
	
	public Proiezione findById(Integer id) {
		return proiezioneRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Proiezione non trovata"));
	}
	
	public List<Proiezione> findByFilm(Integer idFilm) {
		return proiezioneRepository.findByFilm(filmService.findById(idFilm));
	}

	public List<Proiezione> findBySala(Integer idSala) {
		return proiezioneRepository.findBySala(salaService.findById(idSala));
	}

	public List<Proiezione> findByDataOraBetween(LocalDateTime inizio, LocalDateTime fine) {
		if (inizio == null || fine == null || fine.isBefore(inizio)) {
			throw new BadRequestException("Intervallo di date non valido");
		}
		return proiezioneRepository.findByDataOraBetween(inizio, fine);
	}
	
	public List<Proiezione> findAll() {
		return proiezioneRepository.findAll();
	}
	
	public Proiezione update(Integer id, Integer idFilm, Integer idSala, LocalDateTime dataOra,
			BigDecimal prezzoBiglietto) {
		
		validaCampi(dataOra, prezzoBiglietto);
		
		Proiezione proiezione = findById(id);
		Film film = filmService.findById(idFilm);
		Sala sala = salaService.findById(idSala);

		if (salaOccupata(sala, dataOra, film.getDurata(), id)) {
			throw new ConflictException("La sala è occupata");
		}

		proiezione.setFilm(film);
		proiezione.setSala(sala);
		proiezione.setDataOra(dataOra);
		proiezione.setPrezzoBiglietto(prezzoBiglietto);

		return proiezioneRepository.save(proiezione);
	}
	
	public void delete(Integer id) {
		Proiezione proiezione = findById(id);
		proiezioneRepository.delete(proiezione);
	}

}
