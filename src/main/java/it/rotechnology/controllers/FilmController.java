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

import it.rotechnology.dto.FilmRequest;
import it.rotechnology.dto.FilmResponse;
import it.rotechnology.entities.Film;
import it.rotechnology.services.FilmService;

@RestController
@RequestMapping("/api/film")
public class FilmController {

	private final FilmService filmService;

	public FilmController(FilmService filmService) {
		this.filmService = filmService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public FilmResponse create(@RequestBody FilmRequest request) {
		Film film = filmService.create(
				request.titolo(),
				request.descrizione(), 
				request.durata(), 
				request.annoUscita(), 
				request.regista(), 
				request.idGeneri());
		return FilmResponse.from(film);
	}
	
	@GetMapping("/{id}")
	public FilmResponse findById(@PathVariable Integer id) {
		return FilmResponse.from(filmService.findById(id));
	}
	
	@GetMapping("/titolo/{titolo}")
	public List<FilmResponse> findByTitolo(@PathVariable String titolo) {
		return filmService.findByTitolo(titolo)
				.stream()
				.map(FilmResponse::from)
				.toList();
	}
	
	@GetMapping("/regista/{regista}")
	public List<FilmResponse> findByRegista(@PathVariable String regista){
		return filmService.findByRegista(regista)
				.stream()
				.map(FilmResponse::from)
				.toList();
	}
	
	@GetMapping("/genere/{nomeGenere}")
	public List<FilmResponse> findByGenere(@PathVariable String nomeGenere){
		return filmService.findByGenere(nomeGenere)
				.stream()
				.map(FilmResponse::from)
				.toList();
	}
	
	@GetMapping
	public List<FilmResponse> findAll(){
		return filmService.findAll()
				.stream()
				.map(FilmResponse::from)
				.toList();
	}
	
	@PutMapping("/{id}")
	public FilmResponse update(@PathVariable Integer id, @RequestBody FilmRequest request){
		Film film = filmService.update(id,
				request.titolo(), 
				request.descrizione(), 
				request.durata(), 
				request.annoUscita(), 
				request.regista(), 
				request.idGeneri());
		return FilmResponse.from(film);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		filmService.delete(id);
	}
	
}
