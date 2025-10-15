package com.epp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.epp.entity.Pelicula;
import com.epp.entity.PeliculasCompartidas;
import com.epp.entity.PeliculasCompartidasId;
import com.epp.entity.Users;
import com.epp.repository.PeliculaCompartidaRepository;
import com.epp.repository.PeliculaJpaRepository;
import com.epp.repository.UsersJpaRepository;
import com.epp.service.PeliculasCompartidasService;

@Service
public class PeliculasCompartidasImpl implements PeliculasCompartidasService{
	@Autowired
    private PeliculaCompartidaRepository peliculaCompartidaRepository;

    @Autowired
    private UsersJpaRepository userRepository;

    @Autowired
    private PeliculaJpaRepository peliculaRepository;
	
	@Override
	public void compartirPelicula(String peliculaId, String remitenteEmail, String destinatarioEmail) {
		Pelicula pelicula = peliculaRepository.findByCodigo(peliculaId);
                
        Users remitente = userRepository.findByEmail(remitenteEmail);
                
        Users destinatario = userRepository.findByEmail(destinatarioEmail);
                

        if (pelicula != null && remitente != null && destinatario != null) {
            // Crea el ID compuesto para la relación de películas compartidas
            PeliculasCompartidasId id = new PeliculasCompartidasId(pelicula.getCodigo(), remitente.getEmail(), destinatario.getEmail());
            
            // Crea la relación de película compartida
            PeliculasCompartidas peliculaCompartida = new PeliculasCompartidas(id, pelicula, remitente, destinatario);
            
            // Guarda la relación de la película compartida
            peliculaCompartidaRepository.save(peliculaCompartida);

            // Agregar la película directamente a la lista de películas del destinatario
            if (destinatario.getPeliculas() != null) {
                destinatario.getPeliculas().add(pelicula); // Agrega la película al destinatario
                userRepository.save(destinatario); // Guarda el destinatario actualizado
            }
        }
		
	}

	@Override
	public List<PeliculasCompartidas> obtenerPeliculasCompartidas(String destinatarioEmail) {
        Users destinatario = userRepository.findByEmail(destinatarioEmail);
        return (destinatario != null) ? peliculaCompartidaRepository.findByDestinatario(destinatario) : List.of();
    }

	@Override
	public void compartirPelicula(PeliculasCompartidas peliculaCompartida) {
		
		
	}

}
