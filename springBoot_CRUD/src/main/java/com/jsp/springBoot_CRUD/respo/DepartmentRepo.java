package com.jsp.springBoot_CRUD.respo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springBoot_CRUD.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer> {
	
	Optional<Department> findByDname(String name);
}
