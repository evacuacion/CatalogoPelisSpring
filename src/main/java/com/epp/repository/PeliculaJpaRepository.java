package com.epp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.epp.entity.Pelicula;
import com.epp.entity.Users;

import jakarta.transaction.Transactional;


public interface PeliculaJpaRepository extends JpaRepository<Pelicula, String>{
	
	List<Pelicula> findByUsersEmail(String email);
	List<Pelicula> findByUsersEnviados(Users usersEnviados);

	
	@Modifying
    @Transactional
    @Query("DELETE FROM Pelicula p WHERE p.codigo = :codigo")
	void deleteByCodigo(String codigo);
	
	Pelicula findByCodigo(@Param("codigo") String codigo);

}
