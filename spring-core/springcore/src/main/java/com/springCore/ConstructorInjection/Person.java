package com.springCore.ConstructorInjection;

public class Person {
	private String name;
	private int id;
	private Certificate certificate;
	
	
	
	public Person(String name,int id, Certificate certificate) {
		this.name = name;
		this.id = id;
		this.certificate = certificate;
		}



	@Override
	public String toString() {
		return " " + name + " " +id + "{ "+this.certificate.name+"}" ;
	}
	
	
	
}
