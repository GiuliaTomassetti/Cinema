package it.rotechnology.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Film;
import it.rotechnology.entities.Genere;

public interface FilmRepository extends JpaRepository<Film, Integer> {

	List<Film> findByTitoloContainingIgnoreCase(String titolo);
	
	List<Film> findByRegista(String regista);
	
	List<Film> findByGeneriContaining(Genere genere);
	
}
