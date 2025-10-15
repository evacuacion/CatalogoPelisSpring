package com.epp.entity;



import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name= "users")
public class Users {

	@Column @NotNull
	private String nombre;
	@Column @NotNull
	private String apellido;
	@Column @NotNull @Id 
	@Email
	private String email;
	@Column(name="anioNacimiento") @NotNull
	private int anioNacimiento;
	@Column @NotNull 
	private String password;
	@Column @NotNull
	private String telefono;
	
	
	@OneToMany(mappedBy = "users", cascade = CascadeType.ALL)
    private List<Pelicula> peliculas;
	
	
	
	public Users(@NotNull String nombre, @NotNull String apellido, @NotNull @Email String email,
			@NotNull int anioNacimiento, @NotNull String password, @NotNull String telefono, List<Pelicula> peliculas) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
		this.anioNacimiento = anioNacimiento;
		this.password = password;
		this.telefono = telefono;
		this.peliculas = peliculas;
	}

	public List<Pelicula> getPeliculas() {
		return peliculas;
	}

	public void setPeliculas(List<Pelicula> peliculas) {
		this.peliculas = peliculas;
	}

	// Método para copiar los datos de otro objeto Users
    public void copia(Users other) {
        if (other != null) {
            this.nombre = other.nombre;
            this.email = other.email;
            this.password = other.password;
            
        }
    }
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAnioNacimiento() {
		return anioNacimiento;
	}
	public void setAnioNacimiento(int anioNacimiento) {
		this.anioNacimiento = anioNacimiento;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

