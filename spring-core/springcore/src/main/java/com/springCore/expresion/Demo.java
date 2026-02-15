package com.springCore.expresion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	@Value("#{22+22}") //this is simple expretion 
	private int a;
	
	@Value("#{ T(java.lang.Math).sqrt(25)}") // this is an static method expresion
	private int b;
	
	@Value("#{T(java.lang.Math).PI}") // this will put the static method  PI value
	private double p;
	
	@Value("#{ new java.lang.String('Atish')}") // object assigning and calling
	private String name;
	

	@Value("#{5 - 2 > 2 }")
	private boolean isActive;
	
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	
	public double getP() {
		return p;
	}
	public void setP(double p) {
		this.p = p;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Demo [a=" + a + ", b=" + b + ", p=" + p + ", name=" + name + ", isActive=" + isActive + "]";
	}
	
	
	
	
	
}
