package com.epp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.epp.entity.Users;
import com.epp.repository.UsersJpaRepository;
import com.epp.service.UsersService;

@Service
public class UsersImpl implements UsersService{

	@Autowired
	@Qualifier("UsersJpaRepository")
	private UsersJpaRepository usersJpaRepository;
	
	
	@Override
	public Users findById(String email) {
		// TODO Auto-generated method stub
		 return usersJpaRepository.findByEmail(email);
	}

	@Override
	public void save(Users user) {
		usersJpaRepository.save(user); 
		
	}

	@Override
	public void delete(String email) {
		usersJpaRepository.deleteById(email);
		
	}

	@Override
	public boolean loginUser(String email, String password) {
		Optional<Users> usuario = usersJpaRepository.findByEmailAndPassword(email, password);
		return usuario.isPresent();
	}

	@Override
	public List<Users> findAll() {
		return usersJpaRepository.findAll();
	}

}
