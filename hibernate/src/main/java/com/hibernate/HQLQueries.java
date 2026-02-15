package com.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class HQLQueries {
	
	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	
	public  List<Student> getAllStudentHQL(){
		try(Session session = sessionFactory.openSession()) {
			
			String getHQL = "FROM Student";
			Query<Student> query = session.createQuery(getHQL,Student.class);
			
			return query.list();		
			
		}
	}
	
	//byName
	public Student getStudentByNameHQL(String name) {
		
		try(Session session = sessionFactory.openSession()){
			
			String getByNameHql = "FROM Student WHERE name = :studentName";
			
			Query<Student> query = session.createQuery(getByNameHql,Student.class );
			
			query.setParameter("studentName", name);
			
			return query.uniqueResult();
			
		}
	}
	
	
	//Criteria API
	//get all the student from same college
	
	public List<Student> getStudentsByCollegeName(String college){
		
		try(Session session = sessionFactory.openSession()){
			
			HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			
			CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);
			
			Root<Student> root = query.from(Student.class);
			
			query.select(root).where(criteriaBuilder.equal(root.get("college"),college));
			
			Query<Student> query2 = session.createQuery(query);
			
			return query2.getResultList();
			
			
		}
	}
}
