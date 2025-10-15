package com.epp.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.epp.entity.Users;

@Repository("UsersJpaRepository")
public interface UsersJpaRepository extends JpaRepository<Users, String> {
	
	Optional<Users> findByEmailAndPassword(String email, String password);
	
	List<Users> findAll();
	
	Users findByEmail(String email);
	

}
