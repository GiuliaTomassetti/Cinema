package it.rotechnology.dto;

import java.util.Set;

public record FilmRequest(
		String titolo,
		String descrizione,
		Integer durata,
		Integer annoUscita,
		String regista,
		Set<Integer> idGeneri) {
}