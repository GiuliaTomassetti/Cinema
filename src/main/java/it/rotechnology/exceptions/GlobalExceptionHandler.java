package it.rotechnology.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private ResponseEntity<Map<String, Object>> risposta(HttpStatus status, String messaggio) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", status.value());
		body.put("errore", status.getReasonPhrase());
		body.put("messaggio", messaggio);
		return ResponseEntity.status(status).body(body);
	}
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(NotFoundException e){
		return risposta(HttpStatus.NOT_FOUND, e.getMessage());
	}
	
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<Map<String, Object>> handleConflict(ConflictException e){
		return risposta(HttpStatus.CONFLICT, e.getMessage());
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<Map<String, Object>> handleBadRequest(BadRequestException e){
		return risposta(HttpStatus.BAD_REQUEST, e.getMessage());
	}
	
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<Map<String, Object>> handleBadCredentials() {
		return risposta(HttpStatus.UNAUTHORIZED, "Credenziali non valide");
	}
	
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Map<String, Object>> handleAccessDenied(AccessDeniedException e) {
		return risposta(HttpStatus.FORBIDDEN, "Permessi insufficienti");
	}

}
