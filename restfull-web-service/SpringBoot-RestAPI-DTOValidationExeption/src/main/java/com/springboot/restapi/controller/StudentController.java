package com.springboot.restapi.controller;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.dto.RequestDTO;
import com.springboot.restapi.dto.ResponseDTO;
import com.springboot.restapi.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/student")
	public ResponseDTO createStudent(@Valid @RequestBody RequestDTO dto) {
		
		ResponseDTO student = studentService.createStudent(dto);
		
		return student;
		
	}
	
	@GetMapping("/student")
	public Page<ResponseDTO> getAllStudent(
			@RequestParam(defaultValue = "0") int page ,
			@RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "id")String sort,
			@RequestParam(defaultValue =  "asc") String order){
		
		Sort.Direction dir = order.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
		
		org.springframework.data.domain.Pageable pageable = PageRequest.of(page, size,Sort.by(dir,sort));
		
		return  studentService.getAllStudent(pageable);
	}
	
//	@GetMapping("/student")
//	public List<ResponseDTO> getAllStudent() {
//		
//		return studentService.getAllStudent();	
//	}
	
	@GetMapping("/student/{id}")
	public ResponseDTO getById(@PathVariable Integer id) {
		ResponseDTO byId = studentService.getById(id);
		return byId;
	}
	
	@PutMapping("/student/{id}")
	public ResponseDTO updateStudent(@PathVariable Integer id , @Valid @RequestBody RequestDTO dto) {
		
		return studentService.updateStudent(id, dto);
	}
	
	@DeleteMapping("/student/{id}")
	public void deleteStudent(@PathVariable Integer id) {		
		studentService.deleteStudent(id);
	}
}	
