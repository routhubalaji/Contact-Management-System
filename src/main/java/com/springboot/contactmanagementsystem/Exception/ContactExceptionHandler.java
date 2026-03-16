package com.springboot.contactmanagementsystem.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.springboot.contactmanagementsystem.Entity.ResponseStructure;

@ControllerAdvice
public class ContactExceptionHandler {

	@ExceptionHandler(ContactNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleCNF(ContactNotFoundException exception)
	{
		
		ResponseStructure<String> str = new ResponseStructure<>();
		str.setMessage(exception.getMessage());
		str.setData(null);
		str.setStatusCode(HttpStatus.NOT_FOUND.value());
		return new ResponseEntity<ResponseStructure<String>> (str,HttpStatus.NOT_FOUND);
		
	}
	
	
}
