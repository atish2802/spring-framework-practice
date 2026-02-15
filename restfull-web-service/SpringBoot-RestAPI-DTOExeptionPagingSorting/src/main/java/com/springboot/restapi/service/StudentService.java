package com.springboot.restapi.service;

import org.springframework.data.domain.Page;

import com.springboot.restapi.dto.StudentDTOReq;
import com.springboot.restapi.dto.StudentDTORes;

public interface StudentService {
	
	StudentDTORes createStudent(StudentDTOReq s);
	Page<StudentDTORes> getAllStudent(int page , int size , String sortBy , String direction);
//	List<StudentDTORes> getAllStudent();
	StudentDTORes getById(Integer id);
	StudentDTORes updateStudent(Integer id , StudentDTOReq s);
	void deleteStudent(Integer id);
	
	
	
//	Student createStudent(Student s);
//	List<Student> getAllStudent();
//	Optional<Student> getById(Integer id);
//	Student updateStudent(int id ,Student newStudent);
//	void deleteStudent(Integer id);
}
