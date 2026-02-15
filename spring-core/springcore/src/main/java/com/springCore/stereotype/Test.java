package com.springCore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springCore/stereotype/configStereo.xml");
		
		Teacher teacher = context.getBean("teacher",Teacher.class);
		
		System.out.println(teacher);
	}
}
