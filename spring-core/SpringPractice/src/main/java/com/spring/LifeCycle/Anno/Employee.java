package com.spring.LifeCycle.Anno;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee {
	private String name;
	private int number;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	
	@PostConstruct
	public void start() {
		System.out.println("Starting....");
	}
	
	@PreDestroy
	public void end() {
		System.out.println("Ending....");
	}
	public Employee(String name, int number) {
		super();
		this.name = name;
		this.number = number;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", number=" + number + "]";
	}
	
	
}
