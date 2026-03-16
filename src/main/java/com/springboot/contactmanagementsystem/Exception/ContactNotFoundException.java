package com.springboot.contactmanagementsystem.Exception;

public class ContactNotFoundException extends RuntimeException{

	public ContactNotFoundException(String message) {
		super(message);
	}
	
}
