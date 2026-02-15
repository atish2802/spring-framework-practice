package com.spring.LifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/LifeCycle/config.xml");
		
		Shop s1 = context.getBean("s1",Shop.class);
		
		System.out.println(s1.getName());
		System.out.println(s1.getAddress());
		
		((AbstractApplicationContext) context).close();
	}

	
}
