package com.springCore.LifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Student {
	private String subject;

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Student [subject=" + subject + "]";
	}
	@PostConstruct
	public void start() {
		System.out.println("Starting");
	}
	
	@PreDestroy
	public void end() {
		System.out.println("Ending");
	}
}
