package com.springboot.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

}
