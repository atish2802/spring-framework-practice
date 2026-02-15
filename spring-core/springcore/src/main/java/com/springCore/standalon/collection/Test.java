package com.springCore.standalon.collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springCore/standalon/collection/configStandalon.xml");
		
		Person person1 = context.getBean("person1",Person.class);
		
		System.out.println(person1);
		System.out.println(person1.getFriends().getClass().getName());
		System.out.println(person1.getFees());
		System.out.println(person1.getFees().getClass().getName());
	}
}
