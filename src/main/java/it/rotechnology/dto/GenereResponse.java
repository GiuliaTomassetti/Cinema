package it.rotechnology.dto;

import it.rotechnology.entities.Genere;

public record GenereResponse(Integer id, String nome) {
	
	public static GenereResponse from (Genere genere) {
		return new GenereResponse(genere.getId(), genere.getNome());
	}
	
}
