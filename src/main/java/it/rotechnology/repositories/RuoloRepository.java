package it.rotechnology.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rotechnology.entities.Ruolo;
import it.rotechnology.entities.TipoRuolo;

public interface RuoloRepository extends JpaRepository<Ruolo, Integer> {

    Optional<Ruolo> findByNome(TipoRuolo nome);
}