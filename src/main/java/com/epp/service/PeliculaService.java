package com.epp.service;

import java.util.List;

import com.epp.entity.Pelicula;
import com.epp.entity.Users;

public interface PeliculaService {
	void guardarPelicula(Pelicula pelicula);
    List<Pelicula> obtenerTodasLasPeliculas();
    public List<Pelicula> findByUsersEnviados(Users usuario);
    public List<Pelicula> obtenerPeliculasPorUsuario(String email);
    Pelicula obtenerPeliculaPorCodigo(String codigo);
    void borrarPeliculaPorCodigo(String codigo);
	
}
