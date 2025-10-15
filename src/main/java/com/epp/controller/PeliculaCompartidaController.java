package com.epp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.epp.entity.Pelicula;
import com.epp.entity.PeliculasCompartidas;
import com.epp.entity.Users;
import com.epp.service.PeliculaService;
import com.epp.service.PeliculasCompartidasService;
import com.epp.service.UsersService;

@Controller
@RequestMapping("/pelis")
public class PeliculaCompartidaController {
	 @Autowired
	    private PeliculasCompartidasService peliculaCompartidaService;
	 @Autowired
	 	private UsersService usersService;
	 @Autowired
	 	private PeliculaService peliculaService;

	 @PostMapping("/{peliculaId}/{destinatarioEmail}")
	 public String compartirPelicula(@PathVariable String peliculaId,
	                                 @RequestParam String remitenteEmail,
	                                 @PathVariable String destinatarioEmail) {
	     // Encuentra las instancias de usuario
	     Users remitente = usersService.findById(remitenteEmail);
	     Users destinatario = usersService.findById(destinatarioEmail);

	     // Encuentra la película
	     Pelicula pelicula = peliculaService.obtenerPeliculaPorCodigo(peliculaId);

	     // Lógica de compartición de película
	     PeliculasCompartidas peliculaCompartida = new PeliculasCompartidas();
	     peliculaCompartida.setPelicula(pelicula);
	     peliculaCompartida.setRemitente(remitente);
	     peliculaCompartida.setDestinatario(destinatario);
	     peliculaCompartidaService.compartirPelicula(peliculaCompartida);
	     
	     return "redirect:/pelis/compartidas/" + destinatarioEmail;
	 }

	    @GetMapping("/compartidas/{email}")
	    public String obtenerPeliculasCompartidas(@PathVariable String email, Model model) {
	        List<PeliculasCompartidas> peliculas = peliculaCompartidaService.obtenerPeliculasCompartidas(email);
	        model.addAttribute("peliculasCompartidas", peliculas);
	        return "peliscompartidas"; 
	    }
}
