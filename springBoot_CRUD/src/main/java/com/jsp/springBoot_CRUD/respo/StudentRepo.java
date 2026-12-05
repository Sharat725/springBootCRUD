package com.jsp.springBoot_CRUD.respo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springBoot_CRUD.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
