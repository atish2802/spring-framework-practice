package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/config.xml");
		
		Student s1 = context.getBean("s1",Student.class);
		Student s2 = context.getBean("s2",Student.class);
		
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s2.getName());
		System.out.println(s2.getId());
		
		
		System.out.println("---------------------------------------------------------------");
		
		context.getBean("s1",Student.class);
		context.getBean("s2",Student.class);
		
		System.out.println(s1);
		System.out.println(s2);
	}
}
