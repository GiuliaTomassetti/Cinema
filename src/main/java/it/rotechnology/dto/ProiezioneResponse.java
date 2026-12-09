package it.rotechnology.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import it.rotechnology.entities.Proiezione;

public record ProiezioneResponse(
		Integer id,
		Integer idFilm,
		String titoloFilm,
		Integer idSala,
		String nomeSala,
		LocalDateTime dataOra,
		BigDecimal prezzoBiglietto) {

	public static ProiezioneResponse from(Proiezione proiezione) {
		return new ProiezioneResponse(
				proiezione.getId(),
				proiezione.getFilm().getId(),
				proiezione.getFilm().getTitolo(),
				proiezione.getSala().getId(),
				proiezione.getSala().getNome(),
				proiezione.getDataOra(),
				proiezione.getPrezzoBiglietto());
	}
}