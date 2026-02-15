package com.springboot.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.restapi.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {


}
