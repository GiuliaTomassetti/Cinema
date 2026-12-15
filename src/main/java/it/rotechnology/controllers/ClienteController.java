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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.rotechnology.dto.ClienteRequest;
import it.rotechnology.dto.ClienteResponse;
import it.rotechnology.entities.Cliente;
import it.rotechnology.services.ClienteService;

@RestController
@RequestMapping("/api/clienti")
public class ClienteController {

	private final ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ClienteResponse create(@RequestBody ClienteRequest request) {
	    Cliente cliente = clienteService.create(
	            request.nome(),
	            request.cognome(),
	            request.email(),
	            request.telefono(),
	            request.password());
	    return ClienteResponse.from(cliente);
	}

	@GetMapping("/{id}")
	public ClienteResponse findById(@PathVariable Integer id) {
		return ClienteResponse.from(clienteService.findById(id));
	}

	@GetMapping("/ricerca")
	public List<ClienteResponse> findByNomeAndCognome(
			@RequestParam String nome,
			@RequestParam String cognome) {
		return clienteService.findByNomeAndCognome(nome, cognome)
				.stream()
				.map(ClienteResponse::from)
				.toList();
	}
	
	@GetMapping("/email/{email}")
	public ClienteResponse findByEmail(@PathVariable String email) {
		return ClienteResponse.from(clienteService.findByEmail(email));
	}

	@GetMapping
	public List<ClienteResponse> findAll() {
		return clienteService.findAll()
				.stream()
				.map(ClienteResponse::from)
				.toList();
	}

	@PutMapping("/{id}")
	public ClienteResponse update(@PathVariable Integer id, @RequestBody ClienteRequest request) {
		Cliente cliente = clienteService.update(
				id,
				request.nome(),
				request.cognome(),
				request.email(),
				request.telefono());
		return ClienteResponse.from(cliente);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		clienteService.delete(id);
	}

}