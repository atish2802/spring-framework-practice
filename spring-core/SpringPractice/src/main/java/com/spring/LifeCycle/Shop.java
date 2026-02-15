package com.spring.LifeCycle;

public class Shop {
	private String name;
	private String Address;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public Shop(String name, String address) {
		super();
		this.name = name;
		Address = address;
	}
	public Shop() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void init() {
		System.out.println("init method");
	}
	
	public void destroy() {
		System.out.println("Destroy Method");
	}
	
	@Override
	public String toString() {
		return "Shop [name=" + name + ", Address=" + Address + "]";
	}
	
}
