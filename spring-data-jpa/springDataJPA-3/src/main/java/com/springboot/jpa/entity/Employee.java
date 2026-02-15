package com.springboot.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String eName;
	
	private String eDepartment;
	
	private String ePosition;
	
	private long eSalary;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public String geteDepartment() {
		return eDepartment;
	}

	public void seteDepartment(String eDepartment) {
		this.eDepartment = eDepartment;
	}

	public String getePosition() {
		return ePosition;
	}

	public void setePosition(String ePosition) {
		this.ePosition = ePosition;
	}

	public long geteSalary() {
		return eSalary;
	}

	public void seteSalary(long eSalary) {
		this.eSalary = eSalary;
	}

	public Employee(int id, String eName, String eDepartment, String ePosition, long eSalary) {
		super();
		this.id = id;
		this.eName = eName;
		this.eDepartment = eDepartment;
		this.ePosition = ePosition;
		this.eSalary = eSalary;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", eName=" + eName + ", eDepartment=" + eDepartment + ", ePosition=" + ePosition
				+ ", eSalary=" + eSalary + "]";
	}
	
	
}
