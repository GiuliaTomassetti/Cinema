package it.rotechnology.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProiezioneRequest(
		Integer idFilm,
		Integer idSala,
		LocalDateTime dataOra,
		BigDecimal prezzoBiglietto) {
}