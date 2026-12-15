package it.rotechnology.dto;

public record ClienteRequest(
        String nome,
        String cognome,
        String email,
        String telefono,
        String password) {}
