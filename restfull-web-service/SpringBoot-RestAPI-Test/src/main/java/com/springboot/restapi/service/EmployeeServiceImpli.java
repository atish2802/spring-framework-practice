package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.restapi.entity.Employee;
import com.springboot.restapi.repository.EmployeeRepo;

@Service
public class EmployeeServiceImpli implements EmployeeService{
	
	@Autowired
	EmployeeRepo employeeRepo;

	@Override
	public Employee createEmployee(Employee emp) {
		
		Employee save = employeeRepo.save(emp);
		
		return save;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> all = employeeRepo.findAll();
		return all;
	}

	@Override
	public void deleteEmployee(int id ) {
		 employeeRepo.deleteById(id);
		
	}

	@Override
	public Optional<Employee> getById(int id) {
		Optional<Employee> byId = employeeRepo.findById(id);
		return byId;
	}

	@Override
	public Employee updateEmployee(int id, Employee newEmployee) {
		
		Employee oldEmployee = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found")) ;
		
		oldEmployee.setName(newEmployee.getName());
		oldEmployee.setSalary(newEmployee.getSalary());
		
		Employee save = employeeRepo.save(newEmployee);
		
		return save;
	}
	
	
}
