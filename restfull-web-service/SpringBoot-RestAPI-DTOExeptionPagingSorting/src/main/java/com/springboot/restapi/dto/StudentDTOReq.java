package com.springboot.restapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentDTOReq {
	
	@NotBlank(message="This field is mendatory")
	@Size(min = 5 ,max = 30)
	private String name;
	
	@Email(message="Invalid Email Format")
	@NotBlank(message = "This field is mendotory")
	private String email;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
}
