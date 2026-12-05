package com.jsp.springBoot_CRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.respo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo repo;
	
	public Student saveStudent(Student student) {
		return repo.save(student);
	}

}
