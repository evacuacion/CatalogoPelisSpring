 package com.epp.entity;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
@Component
public class Pelicula {
	
	@Id
	@Column 
	@JsonProperty("imdbID")
	private String codigo;
	@Column
	@JsonProperty("Title")
	private String nombre;
	@Column
	@JsonProperty("Director")
	private String director;
	@Column
	@JsonProperty("Year")
	private String anio;
	@Column
	@JsonProperty("Runtime")
	private String duracion;
	@Column
	@JsonProperty("imdbRating")
	private double puntuacion;
	@Column
	@JsonProperty("Plot")
	private String descripcion;
	
	@Column
	@JsonProperty("Poster")
    private String poster;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_email")  // La clave foránea que asocia la película al usuario
    private Users users;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_enviados")  // Añadi esta nueva tabla para enviar peliculas a otros usuarios
    private Users usersEnviados;
	
	


	public String toString() {
        return "Pelicula{" +
               "codigo='" + codigo + '\'' +
               ", titulo='" + nombre + '\'' +
               ", director='" + director + '\'' +
               ", anio=" + anio +
               ", duracion='" + duracion + '\'' +
               ", puntuacion=" + puntuacion +
               ", descripcion='" + descripcion + '\'' +
               ", poster='" + poster + '\'' +
               '}';
    }
	
	
	
	public Pelicula(String codigo, String nombre, String director, String anio, String duracion, double puntuacion,
			String descripcion, String poster, Users users) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.director = director;
		this.anio = anio;
		this.duracion = duracion;
		this.puntuacion = puntuacion;
		this.descripcion = descripcion;
		this.poster = poster;
		this.users = users;
	}

	public Pelicula(String codigo, String nombre, String director, String anio, String duracion, double puntuacion,
			String descripcion, String poster, Users users, Users usersEnviados) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.director = director;
		this.anio = anio;
		this.duracion = duracion;
		this.puntuacion = puntuacion;
		this.descripcion = descripcion;
		this.poster = poster;
		this.users = users;
		this.usersEnviados = usersEnviados;
	}



	public Users getUsersEnviados() {
		return usersEnviados;
	}



	public void setUsersEnviados(Users usersEnviados) {
		this.usersEnviados = usersEnviados;
	}


	public Users getUsers() {
		return users;
	}



	public void setUsers(Users users) {
		this.users = users;
	}




	public String getCodigo() {
		return codigo;
	}


	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getDirector() {
		return director;
	}


	public void setDirector(String director) {
		this.director = director;
	}


	public String getAnio() {
		return anio;
	}


	public void setAnio(String anio) {
		this.anio = anio;
	}


	public String getDuracion() {
		return duracion;
	}


	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}


	public double getPuntuacion() {
		return puntuacion;
	}


	public void setPuntuacion(double puntuacion) {
		this.puntuacion = puntuacion;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public String getPoster() {
		return poster;
	}


	public void setPoster(String poster) {
		this.poster = poster;
	}


	public Pelicula() {
		super();
		// TODO Auto-generated constructor stub
	}



	
	
	

}
