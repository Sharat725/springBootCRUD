package com.jsp.springBoot_CRUD.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ad_id;
	private String city;
	private String state;
	private long pin;
	
	@OneToOne(mappedBy = "address")
	@JsonBackReference
	private Student student;
}
