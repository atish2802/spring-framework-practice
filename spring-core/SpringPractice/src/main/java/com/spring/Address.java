package com.spring;

public class Address {
	private String address;
	private int distanceKm;
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getDistanceKm() {
		return distanceKm;
	}
	public void setDistanceKm(int distanceKm) {
		this.distanceKm = distanceKm;
	}
	public Address(String address, int distanceKm) {
		super();
		this.address = address;
		this.distanceKm = distanceKm;
	}
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Address [address=" + address + ", distanceKm=" + distanceKm + "]";
	}
	
	
}
