package com.epp.service;

import java.util.List;
import java.util.Optional;

import com.epp.entity.Users;

public interface UsersService {
	
	boolean loginUser(String email, String password);
	
	Users findById(String email);  // Obtener un usuario por su email

    void save(Users users);  // Guardar o actualizar un usuario

    void delete(String email);  // Eliminar un usuario por email
    
    List<Users> findAll();

}
