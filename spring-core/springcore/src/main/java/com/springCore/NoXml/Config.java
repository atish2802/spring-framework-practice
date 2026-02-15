package com.springCore.NoXml;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration()
//@ComponentScan(basePackages = "com.springCore.NoXml") 
public class Config {
	
	@Bean
	public Student getStudent() {
		
		Student student = new Student();
		return student;
	}
	
}
