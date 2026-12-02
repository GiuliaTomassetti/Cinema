package it.rotechnology.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

	List<Cliente> findByNomeAndCognomeAllIgnoreCase(String nome, String cognome);
	
	Optional<Cliente> findByEmail(String email);
}
