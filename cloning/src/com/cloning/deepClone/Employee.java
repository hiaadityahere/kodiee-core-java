package com.cloning.deepClone;

public class Employee implements Cloneable {

	private String employeeName;
	private Address address; // reference variable

	public Employee(String employeeName, Address address) {
		super();
		this.employeeName = employeeName;
		this.address = address;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	/**
	 * The process of creating a copy of an existing object with 
	 * the same state in a new memory location, 
	 * where primitives variables are copied independently and 
	 * reference variables point to newly created copies of the 
	 * original referenced objects, is called Deep Cloning.
	 */
	
	@Override
	public Employee clone() throws CloneNotSupportedException {
		
		// first, create a copy of the employee object
		Employee employee = (Employee)super.clone();
		
		// then, create a copy of the Address object and assign it to the cloned Employee
		employee.address = this.address.clone();
		
		return employee;
	}
}
