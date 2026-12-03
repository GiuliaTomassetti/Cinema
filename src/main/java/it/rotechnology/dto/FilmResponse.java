package it.rotechnology.dto;

import java.util.List;

import it.rotechnology.entities.Film;

public record FilmResponse(
		Integer id,
		String titolo,
		String descrizione,
		Integer durata,
		Integer annoUscita,
		String regista,
		List<GenereResponse> generi) {

	public static FilmResponse from(Film film) {
		List<GenereResponse> generi = film.getGeneri().stream()
				.map(GenereResponse::from)
				.toList();

		return new FilmResponse(
				film.getId(),
				film.getTitolo(),
				film.getDescrizione(),
				film.getDurata(),
				film.getAnnoUscita(),
				film.getRegista(),
				generi);
	}
}