package com.thymeleaf.service;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Procedures {
	
	@Column(name="Code")
	private int code;
	@Column(name="Name")
	private String name;
	@Column(name="Cost")
	private double cost;

}