package com.jsp.springBoot_CRUD.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String dname;
	
	@OneToMany(mappedBy = "department", cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	@JsonManagedReference
	private List<Student> s= new ArrayList<Student>(); 
}
