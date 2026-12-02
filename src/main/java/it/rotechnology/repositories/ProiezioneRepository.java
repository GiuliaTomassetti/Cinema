package it.rotechnology.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Film;
import it.rotechnology.entities.Proiezione;
import it.rotechnology.entities.Sala;
import java.time.LocalDateTime;


public interface ProiezioneRepository extends JpaRepository<Proiezione, Integer> {

	List<Proiezione> findByFilm(Film film);
	
	List<Proiezione> findBySala(Sala sala);
	
	List<Proiezione> findByDataOraBetween(LocalDateTime inizio, LocalDateTime fine);
	
}
