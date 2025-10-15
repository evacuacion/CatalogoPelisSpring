package com.epp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.epp.entity.PeliculasCompartidas;
import com.epp.entity.PeliculasCompartidasId;
import com.epp.entity.Users;

public interface PeliculaCompartidaRepository extends JpaRepository<PeliculasCompartidas, PeliculasCompartidasId>{
	List<PeliculasCompartidas> findByDestinatario(Users destinatario);
}
