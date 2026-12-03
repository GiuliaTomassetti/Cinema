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

import it.rotechnology.dto.GenereRequest;
import it.rotechnology.dto.GenereResponse;
import it.rotechnology.entities.Genere;
import it.rotechnology.services.GenereService;

@RestController
@RequestMapping("/api/generi")
public class GenereController {

	private final GenereService genereService;

	public GenereController(GenereService genereService) {
		this.genereService = genereService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public GenereResponse create(@RequestBody GenereRequest request) {
		Genere genere = genereService.create(request.nome());
		return GenereResponse.from(genere);
	}
	
	@GetMapping("/{id}")
	public GenereResponse findById(@PathVariable Integer id) {
		return GenereResponse.from(genereService.findById(id));
	}
	
	@GetMapping("/nome/{nome}")
	public GenereResponse findByNome(@PathVariable String nome) {
		return GenereResponse.from(genereService.findByNome(nome));
	}
	
	@GetMapping
	public List<GenereResponse> findAll(){
		return genereService.findAll()
				.stream()
				.map(GenereResponse::from)
				.toList();
	}
	
	@PutMapping("/{id}")
	public GenereResponse update (@PathVariable Integer id, @RequestBody GenereRequest request) {
		Genere genere = genereService.update(id, request.nome());
		
		return GenereResponse.from(genere);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		genereService.delete(id);
	}
	
}
