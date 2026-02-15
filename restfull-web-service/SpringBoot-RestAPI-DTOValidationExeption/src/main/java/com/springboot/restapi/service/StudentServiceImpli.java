package com.springboot.restapi.service;

import java.awt.print.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.springboot.restapi.dto.RequestDTO;
import com.springboot.restapi.dto.ResponseDTO;
import com.springboot.restapi.entity.Student;
import com.springboot.restapi.repository.StudentRepo;

@Service
public class StudentServiceImpli implements StudentService {
	
	@Autowired
	private StudentRepo  studentRepo;

	@Override
	public ResponseDTO createStudent(RequestDTO dto) {
		
		Student student = new Student();
		student.setName(dto.getName());
		student.setEmail(dto.getEmail());
		
		Student save = studentRepo.save(student);
		
		ResponseDTO response = new ResponseDTO();
		response.setId(save.getId());
		response.setName(save.getName());
		response.setEmail(save.getEmail());
		
		return response;
	}
	
//	@Override
//	public List<ResponseDTO> getAllStudent() {
//		
//		List<Student> allStudent = studentRepo.findAll();
//		
//		List<ResponseDTO> responseList = new ArrayList<>();
//		
//		for(Student s: allStudent) {
//			
//			ResponseDTO responseDTO = new ResponseDTO();
//			responseDTO.setId(s.getId());
//			responseDTO.setName(s.getName());
//			responseDTO.setEmail(s.getEmail());
//			
//			responseList.add(responseDTO);
//		}
//		return responseList;
//	}

	@Override
	public ResponseDTO getById(Integer id) {
		Student student = studentRepo.findById(id).orElseThrow();
		
		ResponseDTO dto = new ResponseDTO();
		dto.setId(student.getId());
		dto.setName(student.getName());
		dto.setEmail(student.getEmail());
		
		return dto ;
	}

	@Override
	public ResponseDTO updateStudent(Integer id, RequestDTO requestDTO) {
		
		Student student =studentRepo.findById(id).orElseThrow();
		student.setName(requestDTO.getName());
		student.setEmail(requestDTO.getEmail());
		
		Student save = studentRepo.save(student);
		
		ResponseDTO response = new ResponseDTO();
		
		response.setId(save.getId());;
		response.setName(save.getName());
		response.setEmail(save.getEmail());
		
		return response;
	}

	@Override
	public void deleteStudent(Integer id) {
		
		studentRepo.deleteById(id);	
	}


	@Override
	public Page<ResponseDTO> getAllStudent(org.springframework.data.domain.Pageable pageable) {
		Page<Student> page = studentRepo.findAll(pageable);
		
		Page<ResponseDTO> dtoPage = page.map(student ->{
			ResponseDTO dto = new ResponseDTO();
			dto.setId(student.getId());
			dto.setName(student.getName());
			dto.setEmail(student.getEmail());
			return dto;
		});
		
		return dtoPage;
	}

	
}
