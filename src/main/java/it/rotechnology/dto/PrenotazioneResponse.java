package it.rotechnology.dto;

import java.time.LocalDateTime;

import it.rotechnology.entities.Prenotazione;
import it.rotechnology.entities.StatoPrenotazione;

public record PrenotazioneResponse(
		Integer id,
		Integer idCliente,
		Integer idProiezione,
		Integer numeroPosti,
		LocalDateTime dataPrenotazione,
		StatoPrenotazione stato) {

	public static PrenotazioneResponse from(Prenotazione prenotazione) {
		return new PrenotazioneResponse(
				prenotazione.getId(),
				prenotazione.getCliente().getId(),
				prenotazione.getProiezione().getId(),
				prenotazione.getNumeroPosti(),
				prenotazione.getDataPrenotazione(),
				prenotazione.getStato());
	}
}