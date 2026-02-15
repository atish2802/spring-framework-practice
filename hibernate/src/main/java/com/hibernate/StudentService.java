package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;

public class StudentService {
	
	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	
	//save student
	
	public void saveStudent(Student student) {
		
		try(Session session = sessionFactory.openSession()) {
			Transaction beginTransaction = session.beginTransaction();
			session.persist(beginTransaction);
			beginTransaction.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	//get By ID
	
	public Student getById(long studentId) {
		
		try(Session session =sessionFactory.openSession()) {
			Student student = session.find(Student.class,studentId);
			return student;
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	//update Student
	
	public Student updateStudent(long studentId,Student student) {
		
		try(Session session = sessionFactory.openSession()){
			
			Transaction transaction = session.beginTransaction();
			
			Student oldStudent = session.find(Student.class, studentId);
			
			if(oldStudent != null) {
				oldStudent.setName(student.getName());
				oldStudent.setPhone(student.getPhone());
				oldStudent.setAbout(student.getAbout());
				oldStudent.setActive(student.isActive());
				
				
				oldStudent = session.merge(oldStudent);
			}
			transaction.commit();
			return oldStudent;
			
		}
	}
	
	//delete student
	
	public void deleteStudent(long studentId) {
		
		try(Session session = sessionFactory.openSession()){
			
			Transaction beginTransaction = session.beginTransaction();
			
			Student student = session.find(Student.class, studentId);
			
			if(student != null) {
				session.remove(student);
			}
			
		beginTransaction.commit();
			
			
		}
	}
}
