package com.springJDBC;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springJDBC.dao.StudentDao;
import com.springJDBC.entity.Student;

public class App 
{
    public static void main( String[] args ) {
    	
//    	ApplicationContext context = new ClassPathXmlApplicationContext("com/springJDBC/config.xml");
    	ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);
    	
    	
    	StudentDao studentDao = context.getBean("studentDao",StudentDao.class);
    	
    	Student student = new Student();
    	
//		System.out.println("-----------insert query----------------");    	
//    	student.setsID(104);
//    	student.setsName("Pratap");
//    	student.setsCity("Bhopal");
//    	
//    	int result = studentDao.insert(student);
//    	
//    	System.out.println(result + " rows affected");
//    	
    	
    	
//    	System.out.println("------Upddate Query---------");
//    	
//    	
//    	student.setsID(104);
//    	student.setsName("Saurabh");
//    	student.setsCity("Dombivali ");
//    	
//    	int result = studentDao.update(student);
//    	
//    	System.out.println(result+ " rows affected ! ");
    	
    	
//    	System.out.println("------Delete Query---------");
//    	
//    	Scanner sc = new Scanner(System.in);
//    	
//    	System.out.println("Enter the Student id you want to delete ");
//    	
//    	int id = sc.nextInt();
//    	
//    	
//    	student.setsID(id);
//    	
//    	int result = studentDao.delete(student);
//    	
//    	System.out.println(result + " row deleted ");

    	
//    	System.out.println("--------------select single row query----------------- ");
//    	
//    	
//    	Student s1 = studentDao.getStudent(103);
//    	System.out.println(s1);
    	
    	System.out.println("--------------select all rows query----------------- ");
    	
    	List<Student> students = studentDao.getAllStudents();
    	
    	for(Student s:students) {
    		System.out.println(s);
    	}
    }
}
