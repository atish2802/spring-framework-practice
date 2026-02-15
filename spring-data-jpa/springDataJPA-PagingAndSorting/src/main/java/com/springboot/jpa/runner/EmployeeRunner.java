package com.springboot.jpa.runner;

import java.awt.print.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.springboot.jpa.entity.Employee;
import com.springboot.jpa.repository.EmployeeRepo;

@Component
public class EmployeeRunner implements CommandLineRunner{
	
	@Autowired
	private EmployeeRepo employeeRepo;

	@Override
	public void run(String... args) throws Exception {
		
			employeeRepo.save(new Employee("Atish", 50000));
	        employeeRepo.save(new Employee("Sahil", 60000));
	        employeeRepo.save(new Employee("Rohan", 55000));
	        employeeRepo.save(new Employee("Neha", 65000));
	        employeeRepo.save(new Employee("Priya", 70000));
	        employeeRepo.save(new Employee("Ravi", 72000));
	        
	        PageRequest pageRequest = PageRequest.of(0, 3,Sort.by("salary").descending());
	        
	        Page<Employee> page = employeeRepo.findAll(pageRequest);
	        
	        System.out.println("Page number : " + page.getNumber());
	        System.out.println("Total pages : " + page.getTotalPages());
	        System.out.println("Total Records : "+ page.getTotalElements());
	        
	        
	        page.getContent().forEach(e->
	        System.out.println(e.getName()+ " - " + e.getSalary()));
		
	}
	

}
