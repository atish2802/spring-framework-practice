package com.springCore.ConstructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context =new ClassPathXmlApplicationContext("com/springCore/ConstructorInjection/configConsInjection.xml");
		
		Person p = (Person) context.getBean("Person");
		

		System.out.println(p);
		
		
		Addition add = (Addition)context.getBean("addition");
		add.doSum();
	}
}
