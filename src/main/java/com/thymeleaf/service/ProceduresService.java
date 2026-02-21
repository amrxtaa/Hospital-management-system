package com.thymeleaf.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;

@Service
public class ProceduresService {

	@Autowired
	private RestTemplate restTemplate;
	
	public List<Procedures> getAllProcedures() {
        ResponseEntity<List<Procedures>> response = restTemplate.exchange(
                "http://localhost:9999/api/procedure",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Procedures>>() {});

        return response.getBody();
	}
	
	public Procedures saveProcedure(Procedures procedures) {
        ResponseEntity<Procedures> response = restTemplate.postForEntity(
                "http://localhost:9999/api/postProcedure",
                procedures,
                Procedures.class);

        return response.getBody();
    }
	
	
	public void updateProcedureCost(int i, double cost) {
	    String updateUrl = "http://localhost:9999/api/procedure/cost/" + i;

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);

	    HttpEntity<Double> requestEntity = new HttpEntity<>(cost, headers);

	    restTemplate.exchange(updateUrl, HttpMethod.PUT, requestEntity, Void.class);
	}
	
	public Procedures getProcedureByCode(int id) {
        String apiUrl = "http://localhost:9999/api/procedure/name/" + id;
        ResponseEntity<Procedures> response = restTemplate.exchange(
            apiUrl,
            HttpMethod.GET,
            null,
            Procedures.class
        );
	

        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        } else {
            return null; // Return null if request fails or procedure not found
        }
    }


	
	
	
	
	
}
