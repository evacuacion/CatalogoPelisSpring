package com.epp.service;

import com.epp.dto.PeliculaDTO;

public interface PeticionGetExterna {
	PeliculaDTO getMovieInfo(String title);	
}
