package com.jsp.springBoot_CRUD.respo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.springBoot_CRUD.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	List<Student> findByName(String name);
	
	List<Student> findByMarksBetween(double min,double max);
	
	List<Student> findByMarksGreaterThan(double marks);
	
	@Query("select s from Student s where s.name=:name AND s.marks>:marks")
	List<Student> findByNameAndMarksGreaterThan(@Param("name") String name, @Param("marks") double marks);
	
	boolean existsByEmail(String email);
}
