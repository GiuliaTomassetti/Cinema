package it.rotechnology.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Cliente;
import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.Proiezione;
import java.time.LocalDateTime;


public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Integer> {

	List<Prenotazione> findByCliente(Cliente cliente);
	
	List<Prenotazione> findByProiezione(Proiezione proiezione);
	
	List<Prenotazione> findByDataPrenotazioneBetween(LocalDateTime inizio, LocalDateTime fine);
	
}
