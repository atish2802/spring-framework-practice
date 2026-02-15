package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import com.springboot.restapi.entity.Employee;

public interface EmployeeService {
	
	Employee createEmployee(Employee emp);
	
	List<Employee> getAllEmployee();
	
	Optional<Employee> getById(int id);
	
	void deleteEmployee(int id);

	Employee updateEmployee(int id ,Employee newEmployee);
}
