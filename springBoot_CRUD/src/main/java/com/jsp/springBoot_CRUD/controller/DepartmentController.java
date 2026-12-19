package com.jsp.springBoot_CRUD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springBoot_CRUD.entity.Department;
import com.jsp.springBoot_CRUD.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	
	@Autowired
	DepartmentService dService;
	
	@PostMapping("/save")
	public Department saveDepartment(@RequestBody Department d) {
		return dService.saveDepartment(d);
	}
	
	@PostMapping("/saveall")
	public List<Department> saveAllSepartments(@RequestBody List<Department> d){
		return dService.saveAllDepartment(d);
	}

}
