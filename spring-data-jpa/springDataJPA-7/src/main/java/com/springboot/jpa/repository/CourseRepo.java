package com.springboot.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer>{
}
