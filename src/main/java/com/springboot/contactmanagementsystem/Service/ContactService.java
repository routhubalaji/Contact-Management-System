package com.springboot.contactmanagementsystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.springboot.contactmanagementsystem.Entity.Contact;
import com.springboot.contactmanagementsystem.Entity.ResponseStructure;
import com.springboot.contactmanagementsystem.Exception.ContactNotFoundException;
import com.springboot.contactmanagementsystem.Repository.ContactRepository;

@Service
public class ContactService {

	
	@Autowired
	private ContactRepository contactRepository;
	
	public ResponseEntity<ResponseStructure<Contact>> addContact(Contact contact)
	{
		ResponseStructure<Contact> str = new ResponseStructure<>();
		str.setData(contactRepository.save(contact));
		str.setMessage("Contact Saved Successfully");
		str.setStatusCode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStructure<Contact>>(str, HttpStatus.CREATED) ;
		
	}
	
	public ResponseEntity<ResponseStructure<Contact>> updateContact(Contact contact, Integer id)
	{
		ResponseStructure<Contact> str = new ResponseStructure<>();
		Optional<Contact> recContact = contactRepository.findById(id);
		
		if(recContact.isPresent())
		{
			Contact existContact = recContact.get();
			existContact.setCity(contact.getCity());
			existContact.setEmail(contact.getEmail());
			existContact.setName(contact.getName());
			existContact.setPhone(contact.getPhone());
			
			str.setData(contactRepository.save(existContact));
			str.setMessage("Contact Updated Successfully");
			str.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<Contact>>(str,HttpStatus.OK);
		}
		throw new ContactNotFoundException("Contact Not Found");
		
		
	}
	
	
	public ResponseEntity<ResponseStructure<String>> deleteContact(Integer id)
	{
		ResponseStructure<String> str = new ResponseStructure<>();
		Optional<Contact> recContact = contactRepository.findById(id);
		
		if(recContact.isPresent())
		{
			contactRepository.deleteById(id);
			str.setData("Success");
			str.setMessage("Deleted");
			str.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<String>>(str,HttpStatus.OK);
		}
		throw new ContactNotFoundException("Contact Not Present");
	}
	
	
	
	public ResponseEntity<ResponseStructure<Optional<Contact>>> searchByPhoneNumber(Long phone)
	{
		ResponseStructure<Optional<Contact>> str = new ResponseStructure<>();
		Optional<Contact> recContact = contactRepository.findByPhone(phone);
		
		if(recContact.isPresent())
		{
			str.setData(recContact);
			str.setMessage("Contact Details Found");
			str.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<Optional<Contact>>>(str,HttpStatus.OK);
		}
		throw new ContactNotFoundException(phone+ " Contact not found");
	}
	
	
	
	public ResponseEntity<ResponseStructure<Optional<Contact>>> searchByName(String name)
	{
		ResponseStructure<Optional<Contact>> str = new ResponseStructure<>();
		Optional<Contact> recContact = contactRepository.findByName(name);
		
		if(recContact.isPresent())
		{
			str.setData(recContact);
			str.setMessage("Contact Details Found");
			str.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<Optional<Contact>>>(str,HttpStatus.OK);
		}
		throw new ContactNotFoundException(name+ " Contact not found");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Contact>>> getAllContacts()
	{
		ResponseStructure<List<Contact>> str = new ResponseStructure<>();
		List<Contact> recContact = contactRepository.findAll();
		
		if(recContact.size()>0)
		{
			str.setData(recContact);
			str.setMessage("Contact Details Found");
			str.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<List<Contact>>>(str,HttpStatus.OK);
		}
		throw new ContactNotFoundException("Contact not found");
	}
	
	
}
