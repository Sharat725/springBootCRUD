package com.jsp.springBoot_CRUD.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.entity.Department;
import com.jsp.springBoot_CRUD.respo.DepartmentRepo;

@Service
public class DepartmentService {
	
	@Autowired
	DepartmentRepo dRepo;
	
	public List<Department> saveAllDepartment(List<Department> d) {
		return dRepo.saveAll(d);
	}
}
