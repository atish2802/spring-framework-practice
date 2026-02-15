package com.springboot.restapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.entities.Books;

@RestController
public class BookController {
	
	@GetMapping("/books")
	public Books books() {
		Books book1 = new Books();
		book1.setId(101);
		book1.setAuthor("DR.Iyar");
		book1.setTitle("Lets learn Java");
		
		return book1;
	}
}
