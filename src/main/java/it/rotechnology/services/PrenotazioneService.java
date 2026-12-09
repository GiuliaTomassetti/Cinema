package it.rotechnology.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import it.rotechnology.entities.Cliente;
import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.entities.StatoPrenotazione;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.exceptions.ConflictException;
import it.rotechnology.exceptions.NotFoundException;
import it.rotechnology.repositories.PrenotazioneRepository;

@Service
public class PrenotazioneService {

	private final PrenotazioneRepository prenotazioneRepository;
	private final ClienteService clienteService;
	private final ProiezioneService proiezioneService;

	public PrenotazioneService(PrenotazioneRepository prenotazioneRepository, ClienteService clienteService,
			ProiezioneService proiezioneService) {
		this.prenotazioneRepository = prenotazioneRepository;
		this.clienteService = clienteService;
		this.proiezioneService = proiezioneService;
	}
	
	private void validaPosti(Integer idProiezione, Integer numeroPosti, Integer postiPrenotati) {
		if (numeroPosti == null || numeroPosti <= 0) {
			throw new BadRequestException("Il numero di posti deve essere maggiore di zero");
		}

		Integer disponibili = postiDisponibili(idProiezione) + postiPrenotati;
		if (numeroPosti > disponibili) {
			throw new ConflictException(
					"Posti insufficienti: richiesti- " + numeroPosti + ", disponibili- " + disponibili);
		}
	}

	private Integer postiDisponibili(Integer idProiezione) {
		Proiezione proiezione = proiezioneService.findById(idProiezione);
		
		int occupati = prenotazioneRepository.findByProiezione(proiezione).stream()
				.filter(p -> p.getStato() == StatoPrenotazione.CONFERMATA)
				.mapToInt(Prenotazione::getNumeroPosti)
				.sum();
		
		return proiezione.getSala().getCapienza() - occupati;
	}
	
	public Prenotazione create(Integer idCliente, Integer idProiezione, Integer numeroPosti) {
		Cliente cliente = clienteService.findById(idCliente);
		Proiezione proiezione = proiezioneService.findById(idProiezione);

		if (proiezione.getDataOra().isBefore(LocalDateTime.now())) {
			throw new ConflictException("La proiezione è già iniziata");
		}

		validaPosti(idProiezione, numeroPosti, 0);

		Prenotazione prenotazione = new Prenotazione();
		prenotazione.setCliente(cliente);
		prenotazione.setProiezione(proiezione);
		prenotazione.setNumeroPosti(numeroPosti);
		prenotazione.setDataPrenotazione(LocalDateTime.now());
		prenotazione.setStato(StatoPrenotazione.CONFERMATA);

		return prenotazioneRepository.save(prenotazione);
	}


	public Prenotazione findById(Integer id) {
		return prenotazioneRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Prenotazione non trovata"));
	}

	public List<Prenotazione> findByCliente(Integer idCliente) {
		return prenotazioneRepository.findByCliente(clienteService.findById(idCliente));
	}

	public List<Prenotazione> findByProiezione(Integer idProiezione) {
		return prenotazioneRepository.findByProiezione(proiezioneService.findById(idProiezione));
	}

	public List<Prenotazione> findAll() {
		return prenotazioneRepository.findAll();
	}

	// aggiungere o diminuire n.posti per la prenotazione
	public Prenotazione update(Integer id, Integer numeroPosti) {
		Prenotazione prenotazione = findById(id);

		if (prenotazione.getStato() == StatoPrenotazione.ANNULLATA) {
			throw new ConflictException("Non si può modificare una prenotazione annullata");
		}

		validaPosti(prenotazione.getProiezione().getId(), numeroPosti, prenotazione.getNumeroPosti());

		prenotazione.setNumeroPosti(numeroPosti);
		return prenotazioneRepository.save(prenotazione);
	}
	
	public Prenotazione annulla(Integer id) {
		Prenotazione prenotazione = findById(id);

		if (prenotazione.getStato() == StatoPrenotazione.ANNULLATA) {
			throw new ConflictException("La prenotazione è già annullata");
		}

		prenotazione.setStato(StatoPrenotazione.ANNULLATA);
		return prenotazioneRepository.save(prenotazione);
	}

}