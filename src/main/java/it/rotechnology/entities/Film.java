package it.rotechnology.entities;

import jakarta.persistence.JoinColumn;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "film")
public class Film {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false, length = 150)
	private String titolo;

	@Column(columnDefinition = "text")
	private String descrizione;

	@Column(nullable = false)
	private Integer durata;

	@Column(name = "anno_uscita")
	private Integer annoUscita;

	@Column(length = 100)
	private String regista;

	@ManyToMany
	@JoinTable(name = "film_genere", joinColumns = @JoinColumn(name = "id_film"), inverseJoinColumns = @JoinColumn(name = "id_genere"))
	private Set<Genere> generi = new HashSet<>();

	public Film() {
	}

	public Film(String titolo, String descrizione, Integer durata, Integer annoUscita, String regista,
			Set<Genere> generi) {
		this.titolo = titolo;
		this.descrizione = descrizione;
		this.durata = durata;
		this.annoUscita = annoUscita;
		this.regista = regista;
		this.generi = generi;
	}
	

	public Film(String titolo, String descrizione, Integer durata, Integer annoUscita, String regista) {
		this.titolo = titolo;
		this.descrizione = descrizione;
		this.durata = durata;
		this.annoUscita = annoUscita;
		this.regista = regista;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Integer getDurata() {
		return durata;
	}

	public void setDurata(Integer durata) {
		this.durata = durata;
	}

	public Integer getAnnoUscita() {
		return annoUscita;
	}

	public void setAnnoUscita(Integer annoUscita) {
		this.annoUscita = annoUscita;
	}

	public String getRegista() {
		return regista;
	}

	public void setRegista(String regista) {
		this.regista = regista;
	}

	public Set<Genere> getGeneri() {
		return generi;
	}

	public void setGeneri(Set<Genere> generi) {
		this.generi = generi;
	}

}
