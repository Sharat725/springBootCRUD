package com.jsp.springBoot_CRUD.respo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springBoot_CRUD.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	List<Student> findByName(String name);
	
	List<Student> findByMarksBetween(double min,double max);
	
	List<Student> findByMarksGreaterThan(double marks);
	
	
}
