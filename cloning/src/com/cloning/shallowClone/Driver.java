package com.cloning.shallowClone;

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException {

		// creates an address object
		Address address = new Address("HSR layout");
		
		// creates the original object
		Employee employee1 = new Employee("Alpha", address);
		
		// create a shallow clone of the original object
		Employee employee2 = employee1.clone();

		// change the are using the cloned object
		employee2.getAddress().setArea("Whitefield");

		// false, because both employee objects are in different memory locations
		System.out.println(employee1 == employee2); // false
		
		// true, because both are pointing to the same Address object
		System.out.println(employee1.getAddress() == employee2.getAddress()); // true
		
		// Whitefield, the change is also reflected in the original object
		System.out.println(employee1.getAddress().getArea()); // Whitefield

	}
}
