package it.rotechnology.dto;

import it.rotechnology.entities.Sala;

public record SalaResponse(Integer id, String nome, Integer capienza) {

	public static SalaResponse from(Sala sala) {
		return new SalaResponse(sala.getId(), sala.getNome(), sala.getCapienza());
	}
}