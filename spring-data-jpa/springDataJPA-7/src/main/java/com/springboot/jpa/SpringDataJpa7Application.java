package com.springboot.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springboot.jpa.entity.Course;
import com.springboot.jpa.entity.Student;
import com.springboot.jpa.repository.CourseRepo;
import com.springboot.jpa.repository.StudentRepo;

@SpringBootApplication
public class SpringDataJpa7Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(SpringDataJpa7Application.class, args);
		
		StudentRepo studentRepo = applicationContext.getBean(StudentRepo.class);
		CourseRepo courseRepo = applicationContext.getBean(CourseRepo.class);
		
        Student s1 = new Student();
        s1.setName("Atish");

        Student s2 = new Student();
        s2.setName("Sahil");

        Course c1 = new Course();
        c1.setTitle("Java Backend");

        Course c2 = new Course();
        c2.setTitle("Spring Boot Masterclass");
        
        s1.getCourses().add(c1);
        s1.getCourses().add(c2);
        s2.getCourses().add(c1);
        
        c1.getStudents().add(s1);
        c1.getStudents().add(s2);
        c2.getStudents().add(s1);
        
        studentRepo.save(s1);
        studentRepo.save(s2);
        
        System.out.println("Student and course saved successfully!");
        
        

		
	}

}
