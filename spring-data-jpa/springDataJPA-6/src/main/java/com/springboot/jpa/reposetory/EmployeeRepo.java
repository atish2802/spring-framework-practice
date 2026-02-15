package com.springboot.jpa.reposetory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}
