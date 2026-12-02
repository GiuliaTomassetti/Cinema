package it.rotechnology.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "proiezione")
public class Proiezione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_film", nullable = false)
	private Film film;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_sala", nullable = false)
	private Sala sala;
	
	@Column(name = "data_ora", nullable = false)
	private LocalDateTime dataOra;
	
	@Column(name = "prezzo_biglietto", nullable = false, precision = 6, scale = 2)
	private BigDecimal prezzoBiglietto;
	
	public Proiezione() {}

	public Proiezione(Film film, Sala sala, LocalDateTime dataOra, BigDecimal prezzoBiglietto) {
		this.film = film;
		this.sala = sala;
		this.dataOra = dataOra;
		this.prezzoBiglietto = prezzoBiglietto;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Film getFilm() {
		return film;
	}

	public void setFilm(Film film) {
		this.film = film;
	}

	public Sala getSala() {
		return sala;
	}

	public void setSala(Sala sala) {
		this.sala = sala;
	}

	public LocalDateTime getDataOra() {
		return dataOra;
	}

	public void setDataOra(LocalDateTime dataOra) {
		this.dataOra = dataOra;
	}

	public BigDecimal getPrezzoBiglietto() {
		return prezzoBiglietto;
	}

	public void setPrezzoBiglietto(BigDecimal prezzoBiglietto) {
		this.prezzoBiglietto = prezzoBiglietto;
	}
	
}
