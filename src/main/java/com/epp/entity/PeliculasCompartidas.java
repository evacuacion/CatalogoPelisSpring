package com.epp.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name= "peliculas_compartidas")
public class PeliculasCompartidas{
	
	
	@EmbeddedId
    private PeliculasCompartidasId id;
	
	@ManyToOne
	
	@JoinColumn(name="pelicula_id", nullable=false, insertable=false, updatable=false)
	private Pelicula pelicula;
	
	@ManyToOne
	@JoinColumn(nullable=false, insertable=false, updatable=false)
	private Users remitente;
	
	@ManyToOne
	@JoinColumn(nullable=false, insertable=false, updatable=false)
	private Users destinatario;

	
	

	public PeliculasCompartidas(PeliculasCompartidasId id, Pelicula pelicula, Users remitente, Users destinatario) {
		super();
		this.id = id;
		this.pelicula = pelicula;
		this.remitente = remitente;
		this.destinatario = destinatario;
	}

	public PeliculasCompartidasId getId() {
		return id;
	}

	public void setId(PeliculasCompartidasId id) {
		this.id = id;
	}

	public Pelicula getPelicula() {
		return pelicula;
	}

	public void setPelicula(Pelicula pelicula) {
		this.pelicula = pelicula;
	}

	public Users getRemitente() {
		return remitente;
	}

	public void setRemitente(Users remitente) {
		this.remitente = remitente;
	}

	public Users getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(Users destinatario) {
		this.destinatario = destinatario;
	}

	

	public PeliculasCompartidas() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
