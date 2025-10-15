package com.epp.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.epp.dto.PeliculaDTO;
import com.epp.entity.Pelicula;
import com.epp.entity.Users;
import com.epp.repository.PeliculaJpaRepository;
import com.epp.repository.UsersJpaRepository;
import com.epp.service.PeliculaService;
import com.epp.service.PeticionGetExterna;
import com.epp.service.UsersService;
import com.epp.service.impl.UsersImpl;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/pelis")
public class PeliculaController {
	private static final String catalogo = "catalogo";
	
	@Autowired
	private final PeticionGetExterna peticionGetExterna;
	
	public PeliculaController(PeticionGetExterna peticionGetExterna) {
        this.peticionGetExterna = peticionGetExterna;
    }
	
	@Autowired
    private PeliculaService peliculaService;
	
	@Autowired
    private UsersService usersService;
	
	

	
	//BUSCADOR DE PELIS
    @GetMapping("/catalogo")
    public String getMovie(@RequestParam (required = false)String titulo, Model model) {
   
    	if (titulo != null && !titulo.isEmpty()) {

            PeliculaDTO movieInfo = peticionGetExterna.getMovieInfo(titulo);

            model.addAttribute("pelicula", movieInfo);
            
            List<Users> usuarios = usersService.findAll();
            System.out.println("Usuarios obtenidos: " + usuarios);
            model.addAttribute("userslist", usuarios);
        } 
        return catalogo; 
    }
    
    
    
    //GUARDAR PELI EN MIS FAV
    @PostMapping("/guardarPelicula")
    public String guardarPelicula(@ModelAttribute Pelicula pelicula, HttpSession session) {
    	String email = (String) session.getAttribute("users");

    	
    	if (email != null) {
            
            Users users = usersService.findById(email);

            	
            	pelicula.setUsers(users);             
                peliculaService.guardarPelicula(pelicula);
                System.out.print(pelicula);
                return "redirect:/pelis/catalogo"; 
            
        } else {
            
            return "redirect:/users/login";
        }
    }
    
    
    //ENVIAR PELI A UN USUARIO
    @PostMapping("/enviarPelicula")
    public String enviarPelicula(@RequestParam("codigo") String codigoPelicula, 
                                 @RequestParam("emailDestino") String emailDestino, 
                                 HttpSession session) {
        String emailOrigen = (String) session.getAttribute("users");

        if (emailOrigen != null && emailDestino != null) {
            Users usuarioDestino = usersService.findById(emailDestino);
            Pelicula pelicula = peliculaService.obtenerPeliculaPorCodigo(codigoPelicula);

            if (usuarioDestino != null && pelicula != null) {
                pelicula.setUsersEnviados(usuarioDestino); // Asignamos el usuario destinatario
                peliculaService.guardarPelicula(pelicula); // Guardamos la actualización
                return "redirect:/pelis/catalogo"; 
            }
        }
        return "redirect:/users/login"; 
    }
    
    //PAGINAS PELIS COMPARTIDAS CONMIGO
    @GetMapping("/compartidas")
    public String pelisCompartidas(Model model, HttpSession session) {
        String emailUsuario = (String) session.getAttribute("users");

        if (emailUsuario != null) {
            Users usuarioActual = usersService.findById(emailUsuario);
            List<Pelicula> pelisCompartidas = peliculaService.findByUsersEnviados(usuarioActual);
            
            model.addAttribute("pelisCompartidas", pelisCompartidas);
            model.addAttribute("users", usuarioActual);
            return "peliscompartidas";  // Nombre del HTML donde mostraremos las películas
        } else {
            return "redirect:/users/login";
        }
    }
    
    //ELIMINAR PELI
    @GetMapping("/borrarpelicula/{codigo}")
    public String borrarPelicula(@PathVariable("codigo") String codigo) {
    	Pelicula pelicula = peliculaService.obtenerPeliculaPorCodigo(codigo);
    	
    	if (pelicula != null) {
            peliculaService.borrarPeliculaPorCodigo(codigo);
        }
    	
        return "redirect:/pelis/mispelis";
    }
    
    //MIS PELIS FAV
    @GetMapping("/mispelis")
    public String misPelis(HttpSession session, Model model) {
    	String email = (String) session.getAttribute("users"); 
    	if (email != null) {
    		Users users = usersService.findById(email);
            model.addAttribute("users", users);
    		
            //LISTAR MIS PELIS GUARDADAS
            List<Pelicula> peliculasGuardadas = peliculaService.obtenerPeliculasPorUsuario(email);
            model.addAttribute("peliculas", peliculasGuardadas); 
            
            //LISTAR USUARIOS EN ENVIAR
            List<Users> usuarios = usersService.findAll();
            System.out.println("Usuarios obtenidos: " + usuarios);
            model.addAttribute("userslist", usuarios);
               
            
            return "mispelis";  
        } else {
            return "redirect:/users/login";  
        }
    }
    
    
    //DETALLES DE LA PELI
    @GetMapping("/detalles/{codigo}")
    public String detalles(@PathVariable("codigo") String codigo, Model model, HttpSession session) {
    	String email = (String) session.getAttribute("users"); 
    	if (email != null) {
    		Users users = usersService.findById(email);
            model.addAttribute("users", users); 
        }
        Pelicula pelicula = peliculaService.obtenerPeliculaPorCodigo(codigo);
        
        // Obtener la puntuación sobre 10 (por ejemplo, 8.5/10)
        double puntuacion10 = pelicula.getPuntuacion(); 
        
        // Convertir a puntuación sobre 5
        double puntuacion5 = puntuacion10 / 2;
        
        // Añadir la puntuación convertida al modelo
        model.addAttribute("puntuacion5", puntuacion5);
        System.out.println("Puntuacion sobre 5: " + puntuacion5);
       
        model.addAttribute("pelicula", pelicula); 
              
        return "detalles";
    }

    
	


}
