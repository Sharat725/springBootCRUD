package com.jsp.springBoot_CRUD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.respo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo repo;
	
	//to insert single student details
	public Student saveStudent(Student student) {
		return repo.save(student);
	}
	
	//to insert multiple student details
	public List<Student> saveAllStudents(List<Student> s){
		return repo.saveAll(s);
	}
	
	//to display all details
	public List<Student> studentFindAll(){
		return repo.findAll();
	}
	
	public Student findById(int id) {
		Optional<Student> s=repo.findById(id);
		if(s.isPresent()) {
			return s.get();
		}
		return null;
	}
	

}
