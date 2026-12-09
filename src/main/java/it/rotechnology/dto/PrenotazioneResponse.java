package it.rotechnology.dto;

import java.time.LocalDateTime;

import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.StatoPrenotazione;

public record PrenotazioneResponse(
		Integer id,
		Integer idCliente,
		String nomeCliente,
		String cognomeCliente,
		Integer idProiezione,
		String titoloFilm,
		LocalDateTime dataOraProiezione,
		Integer numeroPosti,
		LocalDateTime dataPrenotazione,
		StatoPrenotazione stato) {

	public static PrenotazioneResponse from(Prenotazione prenotazione) {
		return new PrenotazioneResponse(
				prenotazione.getId(),
				prenotazione.getCliente().getId(),
				prenotazione.getCliente().getNome(),
				prenotazione.getCliente().getCognome(),
				prenotazione.getProiezione().getId(),
				prenotazione.getProiezione().getFilm().getTitolo(),
				prenotazione.getProiezione().getDataOra(),
				prenotazione.getNumeroPosti(),
				prenotazione.getDataPrenotazione(),
				prenotazione.getStato());
	}
}