package com.jsp.springBoot_CRUD.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.entity.Department;
import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.respo.DepartmentRepo;
import com.jsp.springBoot_CRUD.util.OtpGenerator;

@Service
public class DepartmentService {
	
	@Autowired
	DepartmentRepo dRepo;
	
	@Autowired
	EmailService emailService;
	
	@Autowired
	OtpGenerator generator;
	
	public Department saveDepartment(Department d) {
		for(Student s:d.getS()) {
			String otp = generator.generateOtp();
			s.setOtp(otp);
			emailService.sendOtp(s.getEmail(), otp);
			s.setDepartment(d);
		}
		return dRepo.save(d);
	}
	
	public List<Department> saveAllDepartment(List<Department> d) {
		return dRepo.saveAll(d);
	}
	
}
