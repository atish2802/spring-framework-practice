package com.spring.orm.dao;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.spring.orm.entity.Student;

public class StudentDao {
	
	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	
	//Adding Data 
	@Transactional
	public int insert(Student student) {
		int insert = (int) this.hibernateTemplate.save(student);
		return insert;
		
	}
	
	// Reading  single Data From db 
	public Student getStudent(int studentId) {
		Student student = this.hibernateTemplate.get(Student.class, studentId);
		
		return student;
	}
	
	//	get all data from db 
		List<Student> getAllStudent() {
			List<Student> students = this.hibernateTemplate.loadAll(Student.class);
			return students;
			
		}
	
		//delete data from db 
		@Transactional
		public void delete(int studentId) {
			Student student = this.hibernateTemplate.get(Student.class, studentId);
			this.hibernateTemplate.delete(student);
			
		}
		
		//updating data from db
		@Transactional
		public void updateStudent(Student student) {
			this.hibernateTemplate.update(student);
			
		}
}
