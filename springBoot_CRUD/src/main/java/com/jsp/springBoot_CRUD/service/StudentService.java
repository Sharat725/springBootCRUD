package com.jsp.springBoot_CRUD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.entity.Department;
import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.exception.StudentNotFound;
import com.jsp.springBoot_CRUD.respo.DepartmentRepo;
import com.jsp.springBoot_CRUD.respo.StudentRepo;
import com.jsp.springBoot_CRUD.util.OtpGenerator;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo repo;
	
	@Autowired
	OtpGenerator generator;
	
	@Autowired
	EmailService emailService;
	
	@Autowired
	DepartmentRepo dRepo;
	
	//to insert single student details
//	public Student saveStudent(Student student) {
//		return repo.save(student);
//	}
	
//	public Student saveStudent(Student student) {
//		String otp=generator.generateOtp();
//		student.setOtp(otp);
//		Student s= repo.save(student);
//		emailService.sendOtp(s.getEmail(), otp);
//		return s;
//	}
	
//	public Student saveStudent(Student student) {
//		String otp=generator.generateOtp();
//		student.setOtp(otp);
//		if(repo.existsByEmail(student.getEmail())) {
//			throw new RuntimeException("Student already Exist");
//		}
//		Student s= repo.save(student);
//		emailService.sendOtp(s.getEmail(), otp);
//		return s;
//	}
	
//	public Student saveStudent(Student student) {
//		
//		if(repo.existsByEmail(student.getEmail())) {
//			throw new RuntimeException("Student already Exist");
//		}
//		String otp=generator.generateOtp();
//		student.setOtp(otp);
//		if(student.getAddress()!=null) {
//			student.getAddress().setStudent(student);
//		}
//		Student s= repo.save(student);
//		emailService.sendOtp(s.getEmail(), otp);
//		return s;
//	}
	
	public Student saveStudent(String dname, Student student) {
		//verifying existing student
		if(repo.existsByEmail(student.getEmail())) {
			throw new RuntimeException("Student already Exist");
		}
		
		//fetching department
		Department department=dRepo.findByDname(dname).orElseThrow(()->new RuntimeException("Department not exist"));
		student.setDepartment(department);
		
		//generate random Numbers
		String otp=generator.generateOtp();
		student.setOtp(otp);
		if(student.getAddress()!=null) {
			student.getAddress().setStudent(student);
		}
		Student s= repo.save(student);
		emailService.sendOtp(s.getEmail(), otp);
		return s;
	}
	
	public String verify(int id, String otp) {
		Student s = findById(id);
		if(s.getOtp()!=null && s.getOtp().equals(otp)) {
			s.setOtp("verified");
			repo.save(s);
			return "Verified Successfully";
		}
		return "Not verified";
	}
	
	
	//to insert multiple student details
	public List<Student> saveAllStudents(List<Student> s){
		return repo.saveAll(s);
	}
	
	//to display all details
	public List<Student> studentFindAll(){
		return repo.findAll();
	}
	
	//to findById
	public Student findById(int id) {
		Optional<Student> s=repo.findById(id);
		if(s.isPresent()) {
			return s.get();
		}
		throw new StudentNotFound();
	}
	
	//to update completely
	public Student update(Student s) {
		return repo.save(s);
	}
	
	//to update partially
	public Student partialUpdate(int id,Student edited) {
		Student existing = findById(id);
		existing.setAge(edited.getAge());
		existing.setMarks(edited.getMarks());
		return repo.save(existing);
	}
	
	//to deleteById
	public void deleteById(int id) {
			repo.deleteById(id);
	}
	
	//to delete
	public void delete(int id) {
		Student s=findById(id);
		repo.delete(s);
	}
	
	//to deleteAll
	public void deleteAll() {
		repo.deleteAll();
	}
	
	//findByName
	public List<Student> findByName(String name){
		return repo.findByName(name);
	}
	
	//findByMarks
	public List<Student> findByMarks(double min,double max){
		return repo.findByMarksBetween(min, max);
	}
	
	//findGreaterMarks
	public List<Student> findGreaterMarks(double marks){
		return repo.findByMarksGreaterThan(marks);
	}
	
	//custom query
	public List<Student> findByNameAndMarksGreater(String name,double marks){
		return repo.findByNameAndMarksGreaterThan(name, marks);
	}

}
