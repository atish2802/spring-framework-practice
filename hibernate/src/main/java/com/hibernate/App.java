package com.hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Certificate;
import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;


public class App 
{
    public static void main( String[] args )
    {    	
    	
        System.out.println( "This is my first Hibernate Program!" );
        
        Student student = new Student();
        student.setName("Daval");
        student.setPhone(157710);
        student.setActive(true);
        student.setAbout("This is second Student");
        
        Student student2 = new Student();
        student2.setName("Parag");
        student2.setPhone(17710);
        student2.setActive(true);
        student2.setAbout("This is first Student");
        
        Certificate certificate1 = new Certificate();
        
        certificate1.setTitle("Java certification");
        certificate1.setAbout("This is C++ certificate");
        certificate1.setLink("link");
        certificate1.setStudent(student);
        
        Certificate certificate2 = new Certificate();
        certificate2.setTitle("Python Certificate");
        certificate2.setAbout("This is python Certificate");
        certificate2.setLink("link");
        certificate2.setStudent(student2);
        
        
        student.getCertificate().add(certificate1);
        student2.getCertificate().add(certificate2);
        
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
//        System.out.println(sessionFactory);
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction=null;
          
        try {
			transaction = (Transaction) session.beginTransaction();
			session.persist(student);
			session.persist(student2);
			transaction.commit();
			System.out.println("student save successfully");			
			
		} catch (Exception e) {
			if(transaction != null) {
				 try {
					transaction.rollback();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		}finally {
			session.close();
		}
        
        
    }
}
