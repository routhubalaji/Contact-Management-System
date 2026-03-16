package com.springboot.contactmanagementsystem.Entity;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Contact {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	@Column(nullable=false)
	private String name;
	@Column(nullable=false, unique=true)
	@Digits(integer = 10, fraction = 0, message = "Phone number must be 10 digits")
	private Long phone;
	@Column(nullable=false)
	private String email;
	@Column(nullable=false)
	private String city;
//	@Column(nullable=false)
//	private LocalDateTime createdAt;
//	@Column(nullable=false)
//	private LocalDateTime updatedAt;
	

	public Contact() {
		super();
	}
	
	public Contact(Integer id, String name, Long phone, String email, String city) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.city = city;
	}


//	@PrePersist
//	public void createdOn()
//	{
//		this.createdAt = LocalDateTime.now();
//		this.updatedAt = LocalDateTime.now();
//	}
//
//	@PreUpdate
//	public void updatedOn()
//	{
//		this.updatedAt = LocalDateTime.now();
//	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
		
}
