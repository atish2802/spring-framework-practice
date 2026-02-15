package com.springboot.restapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RequestDTO {
	
	@NotBlank(message = "Name is mendotary")
	private String name;
	
	@NotBlank(message = "Email is mendotary")
	@Email(message = "Email Format is wrong")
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

	public RequestDTO(@NotBlank(message = "Name is mendotary") String name,
			@NotBlank(message = "Email is mendotary") @Email(message = "Email Format is wrong") String email) {
		super();
		this.name = name;
		this.email = email;
	}

	public RequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
