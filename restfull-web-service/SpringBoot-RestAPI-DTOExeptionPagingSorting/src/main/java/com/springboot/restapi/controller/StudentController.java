package com.springboot.restapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.dto.StudentDTOReq;
import com.springboot.restapi.dto.StudentDTORes;
import com.springboot.restapi.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("/student")
	public StudentDTORes createStudent(@Valid @RequestBody StudentDTOReq s) {
		
		return studentService.createStudent(s);
	}
	
	@GetMapping("/student")
	public Page<StudentDTORes> getAllStudents(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "3") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {

	    return studentService.getAllStudent(page, size, sortBy, direction);
	}

	
//	@GetMapping("/student")
//	public Page<StudentDTORes> getAllStudent(@RequestParam int page,@RequestParam int size){
//		Pageable pageable  = PageRequest.of(page, size);
//		return studentService.getAllStudent(pageable);
//				}
//	@GetMapping("/student")
//	public List<StudentDTORes> getAllStudent(){
//		
//		return studentService.getAllStudent();
//	}
	
	@GetMapping("/student/{id}")
	public StudentDTORes getById(@PathVariable Integer id) {
		
		return studentService.getById(id);
		
	}
	
	@PutMapping("/student/{id}")
	public StudentDTORes updateStudent(@PathVariable int id ,@Valid @RequestBody StudentDTOReq s ) {
		return studentService.updateStudent(id, s);
	}
	
	@DeleteMapping("/student/{id}")
	public void deleteStudent(@PathVariable int id) {
		studentService.deleteStudent(id);
	}
}
