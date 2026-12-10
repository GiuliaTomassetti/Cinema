package it.rotechnology.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.entities.Sala;
import it.rotechnology.entities.StatoPrenotazione;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.ConflictException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.PrenotazioneRepository;
import it.rotechnology.repositories.ProiezioneRepository;
import it.rotechnology.repositories.SalaRepository;

@Service
public class SalaService {

	private final SalaRepository salaRepository;
	private final ProiezioneRepository proiezioneRepository;
	private final PrenotazioneRepository prenotazioneRepository;

	public SalaService(SalaRepository salaRepository, ProiezioneRepository proiezioneRepository, PrenotazioneRepository prenotazioneRepository) {
		this.salaRepository = salaRepository;
		this.proiezioneRepository = proiezioneRepository;
		this.prenotazioneRepository = prenotazioneRepository;
	}

	private void validaCampi(String nome, Integer capienza) {
		if (nome == null || nome.isBlank()) {
			throw new BadRequestException("Nome della sala obbligatorio");
		}
		if (capienza == null || capienza <= 0) {
			throw new BadRequestException("La capienza deve essere maggiore di zero");
		}
	}
	
	public Sala create(String nome, Integer capienza) {
		validaCampi(nome, capienza);

		if (salaRepository.findByNome(nome).isPresent()) {
			throw new ConflictException("Sala già presente");
		}

		return salaRepository.save(new Sala(nome, capienza));
	}

	public Sala findById(Integer id) {
		return salaRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Sala non trovata"));
	}

	public Sala findByNome(String nome) {
		return salaRepository.findByNome(nome)
				.orElseThrow(() -> new NotFoundException("Sala non trovata"));
	}

	public List<Sala> findAll() {
		return salaRepository.findAll();
	}

	public Sala update(Integer id, String nome, Integer capienza) {
		
		validaCampi(nome, capienza);

		Sala sala = findById(id);
		
		for (Proiezione proiezione : proiezioneRepository.findBySala(sala)) {
			int postiPrenotati = prenotazioneRepository.findByProiezione(proiezione).stream()
					.filter(prenotazione -> prenotazione.getStato() == StatoPrenotazione.CONFERMATA)
					.mapToInt(Prenotazione::getNumeroPosti)
					.sum();
			
			if (postiPrenotati > capienza) {
				throw new ConflictException("Capienza inferiore ai posti già prenotati per la proiezione");
			}
		}
		
		Optional<Sala> esistente = salaRepository.findByNome(nome);
		if (esistente.isPresent() && !esistente.get().getId().equals(id)) {
			throw new ConflictException("Sala già presente");
		}
		
		sala.setNome(nome);
		sala.setCapienza(capienza);

		return salaRepository.save(sala);
	}

	public void delete(Integer id) {
		Sala sala = findById(id);
		salaRepository.delete(sala);
	}

}