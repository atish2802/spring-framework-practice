package com.springboot.restapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.springboot.restapi.dto.RequestDTO;
import com.springboot.restapi.dto.ResponseDTO;

public interface StudentService {
	
	ResponseDTO createStudent(RequestDTO dto);
	Page<ResponseDTO> getAllStudent(Pageable pageable);
//	List<ResponseDTO> getAllStudent();   //Normal GetRequest
	ResponseDTO getById(Integer id);
	ResponseDTO updateStudent(Integer id , RequestDTO requestDTO);
	void deleteStudent(Integer id);
}
