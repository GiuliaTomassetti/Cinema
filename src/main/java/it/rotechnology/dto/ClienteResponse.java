package it.rotechnology.dto;

import it.rotechnology.entities.Cliente;

public record ClienteResponse(
		Integer id,
		String nome,
		String cognome,
		String email,
		String telefono) {

	public static ClienteResponse from(Cliente cliente) {
		return new ClienteResponse(
				cliente.getId(),
				cliente.getNome(),
				cliente.getCognome(),
				cliente.getEmail(),
				cliente.getTelefono());
	}
}