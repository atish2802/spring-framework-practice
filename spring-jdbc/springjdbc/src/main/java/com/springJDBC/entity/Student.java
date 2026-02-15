package com.springJDBC.entity;

public class Student {
	private int sID;
	private String sName;
	private String sCity;
	
	
	
	public int getsID() {
		return sID;
	}
	public void setsID(int sID) {
		this.sID = sID;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getsCity() {
		return sCity;
	}
	public void setsCity(String sCity) {
		this.sCity = sCity;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Student [sID=" + sID + ", sName=" + sName + ", sCity=" + sCity + "]";
	}
	
}
