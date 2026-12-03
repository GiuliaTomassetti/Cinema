package it.rotechnology.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import it.rotechnology.entities.Proiezione;

public record ProiezioneResponse(
		Integer id,
		Integer idFilm,
		Integer idSala,
		LocalDateTime dataOra,
		BigDecimal prezzoBiglietto) {

	public static ProiezioneResponse from(Proiezione proiezione) {
		return new ProiezioneResponse(
				proiezione.getId(),
				proiezione.getFilm().getId(),
				proiezione.getSala().getId(),
				proiezione.getDataOra(),
				proiezione.getPrezzoBiglietto());
	}
}