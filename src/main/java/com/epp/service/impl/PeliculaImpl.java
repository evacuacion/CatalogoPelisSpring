package com.epp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.epp.entity.Pelicula;
import com.epp.entity.Users;
import com.epp.repository.PeliculaJpaRepository;
import com.epp.service.PeliculaService;

import jakarta.transaction.Transactional;

@Service
public class PeliculaImpl implements PeliculaService{

	@Autowired
	PeliculaJpaRepository peliculaJpaRepository;
	
	@Autowired
	Pelicula pelicula;
	
	@Override
	public void guardarPelicula(Pelicula pelicula) {
		if (pelicula.getCodigo() == null) { // 💡 Si el código no está asignado, generamos uno
	        pelicula.setCodigo(generarCodigoUnico());
	    }
	    peliculaJpaRepository.save(pelicula);
	}

	// 💡 Método auxiliar para generar un código único
	private String generarCodigoUnico() {
		return "PEL-" + System.currentTimeMillis(); // Genera un código basado en el tiempo actual
	}

	@Override
	public List<Pelicula> obtenerTodasLasPeliculas() {
		
		return peliculaJpaRepository.findAll();
	}

	@Override
	public List<Pelicula> obtenerPeliculasPorUsuario(String email) {
		return peliculaJpaRepository.findByUsersEmail(email);
	}

	@Override
	@Transactional
	public void borrarPeliculaPorCodigo(String codigo) {
		peliculaJpaRepository.deleteByCodigo(codigo);
		
	}

	@Override
	public Pelicula obtenerPeliculaPorCodigo(String codigo) {
		return peliculaJpaRepository.findByCodigo(codigo);
	}

	@Override
	public List<Pelicula> findByUsersEnviados(Users usuario) {
		return peliculaJpaRepository.findByUsersEnviados(usuario);
	}
	

	

}
