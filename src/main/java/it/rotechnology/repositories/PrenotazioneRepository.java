package it.rotechnology.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.rotechnology.entities.Cliente;
import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.entities.StatoPrenotazione;

import java.time.LocalDateTime;


public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Integer> {

	List<Prenotazione> findByCliente(Cliente cliente);
	
	List<Prenotazione> findByProiezione(Proiezione proiezione);
	
	List<Prenotazione> findByDataPrenotazioneBetween(LocalDateTime inizio, LocalDateTime fine);
	
	@Query("""
			SELECT COALESCE(SUM(p.numeroPosti), 0L)
			FROM Prenotazione p
			WHERE p.proiezione = :proiezione
			  AND p.stato = :stato
			""")
	long sommaPostiPerProiezioneEStato(@Param("proiezione") Proiezione proiezione,
			@Param("stato") StatoPrenotazione stato);
	
}
