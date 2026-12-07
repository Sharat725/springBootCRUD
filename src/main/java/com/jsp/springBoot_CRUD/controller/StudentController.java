package com.jsp.springBoot_CRUD.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@PostMapping("/save")
	public Student save(@RequestBody Student s) {
		return service.saveStudent(s);
	}
}
