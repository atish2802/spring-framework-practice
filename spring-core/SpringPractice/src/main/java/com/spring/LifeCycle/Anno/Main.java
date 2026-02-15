package com.spring.LifeCycle.Anno;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context  = new ClassPathXmlApplicationContext("com/spring/LifeCycle/Anno/config.xml");
		
		Employee e1 = context.getBean("e1",Employee.class);
		
		System.out.println(e1);
				((AbstractApplicationContext) context).close();
	} 
}
