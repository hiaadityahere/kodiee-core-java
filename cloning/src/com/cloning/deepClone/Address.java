package com.cloning.deepClone;

public class Address implements Cloneable {

	private String area;

	public Address(String area) {
		super();
		this.area = area;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@Override
	public Address clone() throws CloneNotSupportedException {
		return (Address)super.clone();
	}
}
