package com.springboot.jpa.reposetory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.springboot.jpa.entity.Employee;
	
public interface EmployeeRepo  extends JpaRepository<Employee, Integer>{
	
	List<Employee> findByEname(String name);
	
	List<Employee> findById(int id);
	
	List<Employee> findByNameAndDepartment(String name , String department);
	
	List<Employee> findByNameContaining(String keyword);
	
	
	
}
