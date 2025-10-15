package com.epp.service;

import java.util.List;

import com.epp.entity.PeliculasCompartidas;

public interface PeliculasCompartidasService {
	void compartirPelicula(String peliculaId, String remitenteEmail, String destinatarioEmail);
    List<PeliculasCompartidas> obtenerPeliculasCompartidas(String destinatarioEmail);
	void compartirPelicula(PeliculasCompartidas peliculaCompartida);
}
