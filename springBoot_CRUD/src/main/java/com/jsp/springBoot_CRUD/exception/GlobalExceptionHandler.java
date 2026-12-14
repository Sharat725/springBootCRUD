package com.jsp.springBoot_CRUD.exception;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFound.class)
	public String snf(StudentNotFound s) {
		return s.getMessage();
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public String methodArgumentVE(MethodArgumentNotValidException e) {
		return e.getFieldError().getDefaultMessage();
	}
	
}
