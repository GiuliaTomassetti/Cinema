package it.rotechnology.controllers;

import java.util.List;
import org.springframework.security.core.Authentication;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.rotechnology.dto.PrenotazioneRequest;
import it.rotechnology.dto.PrenotazioneResponse;
import it.rotechnology.entities.Prenotazione;
import it.rotechnology.services.PrenotazioneService;

@RestController
@RequestMapping("/api/prenotazioni")
public class PrenotazioneController {

	private final PrenotazioneService prenotazioneService;

	public PrenotazioneController(PrenotazioneService prenotazioneService) {
		this.prenotazioneService = prenotazioneService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PrenotazioneResponse create(@RequestBody PrenotazioneRequest request, Authentication authentication) {

		Prenotazione prenotazione = prenotazioneService.create(authentication.getName(), request.idProiezione(),
				request.numeroPosti());

		return PrenotazioneResponse.from(prenotazione);
	}

	@GetMapping("/{id}")
	public PrenotazioneResponse findById(@PathVariable Integer id) {
		return PrenotazioneResponse.from(prenotazioneService.findById(id));
	}

	@GetMapping("/cliente/{idCliente}")
	public List<PrenotazioneResponse> findByCliente(@PathVariable Integer idCliente) {
		return prenotazioneService.findByCliente(idCliente).stream().map(PrenotazioneResponse::from).toList();
	}

	@GetMapping("/proiezione/{idProiezione}")
	public List<PrenotazioneResponse> findByProiezione(@PathVariable Integer idProiezione) {
		return prenotazioneService.findByProiezione(idProiezione).stream().map(PrenotazioneResponse::from).toList();
	}
	
	@GetMapping("/mie")
	public List<PrenotazioneResponse> findMie(Authentication authentication){
		return prenotazioneService.findByClienteEmail(authentication.getName())
				.stream()
				.map(PrenotazioneResponse::from)
				.toList();
	}

	@GetMapping
	public List<PrenotazioneResponse> findAll() {
		return prenotazioneService.findAll().stream().map(PrenotazioneResponse::from).toList();
	}

	@PutMapping("/{id}")
	public PrenotazioneResponse update(@PathVariable Integer id, @RequestBody PrenotazioneRequest request, 
			Authentication authentication) {
		return PrenotazioneResponse.from(prenotazioneService.update(id, request.numeroPosti(), authentication));
	}

	@PatchMapping("/{id}/annulla")
	public PrenotazioneResponse annulla(@PathVariable Integer id, Authentication authentication) {
		return PrenotazioneResponse.from(prenotazioneService.annulla(id, authentication));
	}

}