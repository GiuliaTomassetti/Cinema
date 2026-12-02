package it.rotechnology.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Sala;

public interface SalaRepository extends JpaRepository<Sala, Integer> {

	Optional<Sala> findByNome(String nome);	
}
