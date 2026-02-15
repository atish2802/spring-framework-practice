package com.spring.orm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entity.Student;

public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
      StudentDao studentDao  = applicationContext.getBean("studentDao" ,StudentDao.class);
      
      Student student = new Student();
     student.setStudentId(104);
      student.setStudentName("Jayesh");
      student.setCity("kalyan");
      
 
      int i = studentDao.insert(student);
      System.out.println(i + " Data inserted successfully !");
      
 
     //reading 
     Student student2 = studentDao.getStudent(101);
     System.out.println(student2);
      
      
      
      
      
      
     
     
      
    }
}
