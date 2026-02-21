package com.thymeleaf.service;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data	

public class Department {
	
	@Column(name="DepartmentID")
	private int departmentID;
	@Column(name="Name")
	private String name;

}
