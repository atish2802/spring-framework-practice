package com.springboot.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.springboot.restapi.dto.StudentDTOReq;
import com.springboot.restapi.dto.StudentDTORes;
import com.springboot.restapi.entity.Student;
import com.springboot.restapi.repository.StudentRepo;

@Service
public class StudentServiceImpli implements StudentService{
	
	@Autowired
	StudentRepo studentRepo;

	@Override
	public StudentDTORes createStudent(StudentDTOReq s) {
		
		Student student = new Student();
		student.setName(s.getName());
		student.setEmail(s.getEmail());
		
		Student savedStudent = studentRepo.save(student);
		
		StudentDTORes response = new StudentDTORes();
		response.setId(savedStudent.getId());
		response.setName(savedStudent.getName());
		response.setEmail(savedStudent.getEmail());
		
		return response;
		
	}
	
	

//	@Override
//	public List<StudentDTORes> getAllStudent() {
//		
//		List<Student> students = studentRepo.findAll();
//		
//		List<StudentDTORes> responseList = new ArrayList<StudentDTORes>();
//		
//		
//		for(Student student : students) {
//			
//			StudentDTORes dto = new StudentDTORes();
//			dto.setId(student.getId());
//			dto.setName(student.getName());
//			dto.setEmail(student.getEmail());
//			
//			responseList.add(dto);
//		}
//		
//		return responseList;
//		
//	}

	@Override
	public StudentDTORes getById(Integer id) {
		
		Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Id missmatch"));
		
		StudentDTORes response = new StudentDTORes();
		response.setId(student.getId());
		response.setName(student.getName());
		response.setEmail(student.getEmail());
		
		return response;
		
	}

	@Override
	public StudentDTORes updateStudent(Integer id, StudentDTOReq s) {
		
		Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Studnt not Found !"));
		
		student.setName(s.getName());
		student.setEmail(s.getEmail());
		
		Student updateStudent = studentRepo.save(student);
		
		StudentDTORes response = new StudentDTORes();
		
		response.setId(updateStudent.getId());
		response.setName(updateStudent.getName());
		response.setEmail(updateStudent.getEmail());
		
		return response;	
		
	}

	@Override
	public void deleteStudent(Integer id) {
		Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not Found !"));
		
		studentRepo.delete(student);	
		
	}



	@Override
	public Page<StudentDTORes> getAllStudent(int page , int size , String sortBy , String direction) {
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size,sort);
		
		Page<Student> studentPage = studentRepo.findAll(pageable);
		
		return studentPage.map(student -> {
			StudentDTORes dto = new StudentDTORes();
			dto.setId(student.getId());
			dto.setName(student.getName());
			dto.setEmail(student.getEmail());
			return dto;
		});
	}

//	@Override
//	public Student createStudent(Student s) {
//		Student save = studentRepo.save(s);
//		return save;
//	}
//
//	@Override
//	public List getAllStudent() {
//		List<Student> all = studentRepo.findAll();
//		return all;
//	}
//	
//	@Override
//	public Optional<Student> getById(Integer id) {
//		Optional<Student> byId = studentRepo.findById(id);
//		return byId;
//	}
//	
//	
//	@Override
//	public void deleteStudent(Integer id) {
//		studentRepo.deleteById(id);
//		
//	}
//
//	@Override
//	public Student updateStudent(int id, Student newStudent) {
//		Student old = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Id is Invalid ! "));
//		old.setName(newStudent.getName());
//		old.setEmail(newStudent.getEmail());
//		
//		Student update = studentRepo.save(newStudent);
//		return update;
//	}

	

}
