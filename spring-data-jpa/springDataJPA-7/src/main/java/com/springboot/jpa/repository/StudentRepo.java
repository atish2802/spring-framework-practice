package com.springboot.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{

}
