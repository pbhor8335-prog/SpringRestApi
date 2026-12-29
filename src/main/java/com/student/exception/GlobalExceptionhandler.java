package com.student.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionhandler {
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleException(MethodArgumentNotValidException m)
	{
		Map<String,Object> errors=new HashMap<String, Object>();
		
		for(FieldError error:m.getBindingResult().getFieldErrors())
		{
			errors.put(error.getField(), error.getDefaultMessage());
		}
		
		Map<String, Object> response=new HashMap<String, Object>();
		response.put("status", 400);
		response.put("message", "validation Failed");
		response.put("erros", errors);
		
		
		return new ResponseEntity<Map<String,Object>>(response,HttpStatus.OK);
	}
	
	@ExceptionHandler(value = DuplicateEmailValidException.class)
	public String duplicateEmailValidation(DuplicateEmailValidException d)
	{
		return d.getMessage();
	}
	
	@ExceptionHandler(value = StudentNotFoundException.class)
	public String studentIdnotfound(StudentNotFoundException s)
	{
		return s.getMessage();
	}
	
	

}
