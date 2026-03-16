package com.springboot.contactmanagementsystem.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.springboot.contactmanagementsystem.Entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository <Contact, Integer>{

	@Query("""
			select c from Contact c
			where (:phone is null or c.phone=:phone)
			""")
	 Optional<Contact> findByPhone(Long phone);
	

	@Query("""
			select c from Contact c
			where (:name is null or c.name=:name)
			""")
	 Optional<Contact> findByName(String name);
	
	


}
