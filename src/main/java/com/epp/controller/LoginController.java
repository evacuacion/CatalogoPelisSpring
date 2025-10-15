package com.epp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.epp.entity.Users;
import com.epp.service.UsersService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/users")
public class LoginController {
	
	public static final String login = "login";
	public static final String registro = "registro";
	
	@Autowired
	private UsersService usersService;
	
	
	
@GetMapping("/login")
	public String login() {	
	return login;
}

@GetMapping("/logout")
public String logout(HttpSession session) {
	System.out.println("Invalidando sesión...");
    session.invalidate();  // Invalida la sesión actual
    return "redirect:/users/login";  
}	

@PostMapping("/loginin")
	public String loguear(@RequestParam String email, @RequestParam String password, RedirectAttributes redirectAttributes, HttpSession session) {
	if(usersService.loginUser(email, password)) {
		session.setAttribute("users", email);
		return "redirect:/pelis/catalogo";
	}else {
		redirectAttributes.addFlashAttribute("error", "Usuario o Contraseña incorrectos");
		return "redirect:/users/login";
	}
}

@GetMapping("/registro")
	public ModelAndView registro() {
	ModelAndView mav = new ModelAndView(registro);
	mav.addObject("user", new Users());
	return mav;
}

@PostMapping("/registrado")
public String registrarUsuario(@ModelAttribute Users user) {
	usersService.save(user);
	return "redirect:/users/login";
}
}
