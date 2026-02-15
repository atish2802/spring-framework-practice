package com.springCore.LifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		
//		ApplicationContext context = new ClassPathXmlApplicationContext("com/springCore/LifeCycle/configSamosa.xml");
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springCore/LifeCycle/configSamosa.xml");
		
		Samosa s1 = (Samosa)context.getBean("s1");
		
	
		System.out.println(s1); 
		
		//for Destroy 
		context.registerShutdownHook();
		
		
		Pepsi p = (Pepsi)context.getBean("pepsi");
	
		
		System.out.println(p);
		
		
		System.out.println("******************");
		
		Student stud = (Student)context.getBean("student");
		
		System.out.println(stud);
		
		
	}
}
