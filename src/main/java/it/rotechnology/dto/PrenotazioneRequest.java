package it.rotechnology.dto;

public record PrenotazioneRequest(
		Integer idCliente,
		Integer idProiezione,
		Integer numeroPosti) {
}