package it.rotechnology.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.rotechnology.dto.ProiezioneRequest;
import it.rotechnology.dto.ProiezioneResponse;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.services.ProiezioneService;

@RestController
@RequestMapping("/api/proiezioni")
public class ProiezioneController {

	private final ProiezioneService proiezioneService;

	public ProiezioneController(ProiezioneService proiezioneService) {
		this.proiezioneService = proiezioneService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProiezioneResponse create(@RequestBody ProiezioneRequest request) {
		Proiezione proiezione = proiezioneService.create(
				request.idFilm(),
				request.idSala(),
				request.dataOra(),
				request.prezzoBiglietto());
		return ProiezioneResponse.from(proiezione);
	}

	@GetMapping("/{id}")
	public ProiezioneResponse findById(@PathVariable Integer id) {
		return ProiezioneResponse.from(proiezioneService.findById(id));
	}

	@GetMapping("/film/{idFilm}")
	public List<ProiezioneResponse> findByFilm(@PathVariable Integer idFilm) {
		return proiezioneService.findByFilm(idFilm)
				.stream()
				.map(ProiezioneResponse::from)
				.toList();
	}

	@GetMapping("/sala/{idSala}")
	public List<ProiezioneResponse> findBySala(@PathVariable Integer idSala) {
		return proiezioneService.findBySala(idSala)
				.stream()
				.map(ProiezioneResponse::from)
				.toList();
	}

	@GetMapping("/periodo")
	public List<ProiezioneResponse> findByDataOraBetween(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inizio,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fine) {
		return proiezioneService.findByDataOraBetween(inizio, fine)
				.stream()
				.map(ProiezioneResponse::from)
				.toList();
	}

	@GetMapping
	public List<ProiezioneResponse> findAll() {
		return proiezioneService.findAll()
				.stream()
				.map(ProiezioneResponse::from)
				.toList();
	}

	@PutMapping("/{id}")
	public ProiezioneResponse update(@PathVariable Integer id, @RequestBody ProiezioneRequest request) {
		Proiezione proiezione = proiezioneService.update(
				id,
				request.idFilm(),
				request.idSala(),
				request.dataOra(),
				request.prezzoBiglietto());
		return ProiezioneResponse.from(proiezione);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		proiezioneService.delete(id);
	}

}