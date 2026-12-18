package com.jsp.springBoot_CRUD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springBoot_CRUD.entity.Student;
import com.jsp.springBoot_CRUD.service.EmailService;
import com.jsp.springBoot_CRUD.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@Autowired
	EmailService es;
	
	@PostMapping("/save/{dname}")
	public Student save(@PathVariable String dname, @Valid @RequestBody Student s) {
		return service.saveStudent(dname,s);
	}
	
	@PostMapping("/saveall")
	public List<Student> saveAll(@RequestBody List<Student> s){
		return service.saveAllStudents(s);
	}
	
	@GetMapping("/findall")
	public List<Student> findAll(){
		return service.studentFindAll();
	}
	
	@GetMapping("/findById/{id}")
	public Student findById(@PathVariable int id) {
		return service.findById(id);
	}
	
	@PutMapping("/update")
	public Student update(@RequestBody Student s) {
		return service.update(s);
	}
	
	@PatchMapping("/partial/{id}")
	public Student partialUpdate(@PathVariable int id, @RequestBody Student s) {
		return service.partialUpdate(id, s);
	}
	
	@DeleteMapping("/deletbyid/{id}")
	public void deleteById(@PathVariable int id) {
		service.deleteById(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable int id) {
		service.delete(id);
	}
	
	@DeleteMapping("/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}
	
	@GetMapping("/find/{name}")
	public List<Student> findByname(@PathVariable String name){
		return service.findByName(name);
	}
	
	@GetMapping("/marks/{min}/{max}")
	public List<Student> findByMarks(@PathVariable double min,@PathVariable double max){
		return service.findByMarks(min, max);
	}
	
	@GetMapping("/marks/{marks}")
	public List<Student> findGreaterMarks(@PathVariable double marks){
		return service.findGreaterMarks(marks);
	}
	
	@GetMapping("/find/{name}/{marks}")
	public List<Student> findByNameAndMarks(@PathVariable String name, @PathVariable double marks){
		return service.findByNameAndMarksGreater(name, marks);
	}
	
	@GetMapping("/sendmail/{setTo}/{sub}/{body}")
	public String sendEmail(@PathVariable String setTo,@PathVariable String sub,@PathVariable String body) {
		return es.sendEmail(setTo, sub, body);
	}
	
	@GetMapping("/verify/{id}/{otp}")
    public String verifyOtp(@PathVariable int id,@PathVariable String otp) {
    	return service.verify(id, otp);
    }
}
