package com.springboot.contactmanagementsystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.repository.ListCrudRepository;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.contactmanagementsystem.Entity.Contact;
import com.springboot.contactmanagementsystem.Entity.ResponseStructure;
//import com.springboot.contactmanagementsystem.Repository.ContactRepository;
import com.springboot.contactmanagementsystem.Service.ContactService;

@RestController
@RequestMapping("/contact")
public class ContactController {

	@Autowired
	ContactService contactService;
	
	@PostMapping(path="/add")
	public ResponseEntity<ResponseStructure<Contact>> addContact(@RequestBody Contact contact){
		return contactService.addContact(contact);
	}
	
	@PutMapping(path="/update/{id}")
	public ResponseEntity<ResponseStructure<Contact>> updateContact(@RequestBody Contact contact,@PathVariable Integer id){
		return contactService.updateContact(contact, id);
	}
	
	@DeleteMapping(path="/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteContact(@PathVariable Integer id){
		return contactService.deleteContact(id);
	}
	
	@GetMapping(path="/search")
	public ResponseEntity<ResponseStructure<Optional<Contact>>> searchByPhoneNumber(@RequestParam Long phone){
		return contactService.searchByPhoneNumber(phone);
	}
	
	
	@GetMapping(path="/search/name")
	public ResponseEntity<ResponseStructure<Optional<Contact>>> searchByName(@RequestParam String name){
		return contactService.searchByName(name);
	}
	
	
	
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Contact>>> getAllContacts(){
		return contactService.getAllContacts();
	}
	
		
}
