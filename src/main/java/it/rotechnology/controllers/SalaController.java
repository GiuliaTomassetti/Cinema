package it.rotechnology.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.rotechnology.dto.SalaRequest;
import it.rotechnology.dto.SalaResponse;
import it.rotechnology.entities.Sala;
import it.rotechnology.services.SalaService;

@RestController
@RequestMapping("/api/sale")
public class SalaController {

	private final SalaService salaService;

	public SalaController(SalaService salaService) {
		this.salaService = salaService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public SalaResponse create(@RequestBody SalaRequest request) {
		Sala sala = salaService.create(request.nome(), request.capienza());
		return SalaResponse.from(sala);
	}

	@GetMapping("/{id}")
	public SalaResponse findById(@PathVariable Integer id) {
		return SalaResponse.from(salaService.findById(id));
	}

	@GetMapping("/nome/{nome}")
	public SalaResponse findByNome(@PathVariable String nome) {
		return SalaResponse.from(salaService.findByNome(nome));
	}

	@GetMapping
	public List<SalaResponse> findAll() {
		return salaService.findAll()
				.stream()
				.map(SalaResponse::from)
				.toList();
	}

	@PutMapping("/{id}")
	public SalaResponse update(@PathVariable Integer id, @RequestBody SalaRequest request) {
		Sala sala = salaService.update(id, request.nome(), request.capienza());
		return SalaResponse.from(sala);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		salaService.delete(id);
	}

}