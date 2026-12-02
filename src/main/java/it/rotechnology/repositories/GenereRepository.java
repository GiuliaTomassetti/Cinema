package it.rotechnology.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Genere;

public interface GenereRepository extends JpaRepository<Genere, Integer> {
	
	Optional<Genere> findByNome(String nome);
	
}
