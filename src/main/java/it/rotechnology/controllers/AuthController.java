package it.rotechnology.controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.rotechnology.dto.LoginRequest;
import it.rotechnology.dto.LoginResponse;
import it.rotechnology.exceptions.BadRequestException;
import it.rotechnology.services.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE)
	public LoginResponse login(@RequestBody LoginRequest request) {
		if (request.email() == null || request.email().isBlank() || request.password() == null
				|| request.password().isBlank()) {
			throw new BadRequestException("Email e password obbligatorie");
		}

		return new LoginResponse(authService.login(request.email(), request.password()));
	}
}