package com.springboot.restapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.entity.Employee;
import com.springboot.restapi.repository.EmployeeRepo;
import com.springboot.restapi.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping("/employee")
	public Employee createEmployee(@RequestBody Employee e) {
		Employee employee = employeeService.createEmployee(e);
		
		return employee;

	}
	
	@GetMapping("/employee")
	public List<Employee> getAllEmployee(Employee e){
		List<Employee> allEmployee = employeeService.getAllEmployee();
		return allEmployee;
	}
	
	@GetMapping("/employee/{id}")
	public Optional<Employee> getById(@RequestBody int  id){
		Optional<Employee> byId = employeeService.getById(id);
		return byId;
	}
	
	@PutMapping("/employee/{id}")
	public Employee updateEmployee(@RequestBody int id ,@PathVariable Employee emp) {
		Employee updateEmployee = employeeService.updateEmployee(id, emp);
		return updateEmployee;
	}
	
	@DeleteMapping("/employee/{id}")
	void deleteEmployee(@PathVariable int id) {
		employeeService.deleteEmployee(id);
		
	}
	
}
