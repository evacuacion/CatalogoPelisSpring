package com.epp.service.impl;



import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.epp.dto.PeliculaDTO;
import com.epp.service.PeticionGetExterna;

@Service
public class GetExternaImpl implements PeticionGetExterna{

	private final RestTemplate restTemplate;

   
    public GetExternaImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
	
    @Override
    public PeliculaDTO getMovieInfo(String title) {
        String apiKey = "fc74d36a"; 
        String url = "http://www.omdbapi.com/?apikey=" + apiKey + "&t=" + title;
        
        // Hacer la solicitud a la API
        PeliculaDTO peliculaDTO = restTemplate.getForObject(url, PeliculaDTO.class);
        
        return peliculaDTO;
    }

	
	
	
	
	

}
