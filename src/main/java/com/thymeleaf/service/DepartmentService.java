package com.thymeleaf.service;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DepartmentService {
	
	@Autowired
	private RestTemplate restTemplate;
	
	public List<Department> getAllDepartment() {
        ResponseEntity<List<Department>> response = restTemplate.exchange(
                "http://localhost:9999/api/department",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Department>>() {});

        return response.getBody();
	}
	
	public Department saveDepartment(Department department) {
        ResponseEntity<Department> response = restTemplate.postForEntity(
                "http://localhost:9999/api/postDepartment",
                department,
                Department.class);

        return response.getBody();
    }
	
	
//	public void updateDepartmentName(int i, String name) {
//	    String updateUrl = "http://localhost:9999/api/department/name/" + i;
//
//	    HttpHeaders headers = new HttpHeaders();
//	    headers.setContentType(MediaType.APPLICATION_JSON);
//
//	    HttpEntity<String> requestEntity = new HttpEntity<>(name, headers);
//
//	    restTemplate.exchange(updateUrl, HttpMethod.PUT, requestEntity, Void.class);
//	}
	
//	public Department getDepartmentByDepartmentID(int id) {
//        String apiUrl = "http://localhost:9999/api/department/name/" + id;
//        ResponseEntity<Department> response = restTemplate.exchange(
//            apiUrl,
//            HttpMethod.GET,
//            null,
//            Department.class
//        );
//	
//
//        if (response.getStatusCode().is2xxSuccessful()) {
//            return response.getBody();
//        } else {
//            return null; // Return null if request fails or department not found
//        }
//    }

}
