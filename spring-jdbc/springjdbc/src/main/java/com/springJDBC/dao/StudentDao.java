package com.springJDBC.dao;

import java.util.List;

import com.springJDBC.entity.Student;

public interface StudentDao {
	
	public int insert(Student student);
	public int update(Student student);
	public int delete(Student student);
	
	public Student getStudent(int studentId);
	
	public List<Student> getAllStudents();


}
