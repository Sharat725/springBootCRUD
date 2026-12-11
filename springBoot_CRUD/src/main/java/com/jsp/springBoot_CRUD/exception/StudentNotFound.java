package com.jsp.springBoot_CRUD.exception;

public class StudentNotFound extends RuntimeException {
	
	@Override
	public String getMessage() {
		return "Student Not Found";
	}

}
