package com.cloning.deepClone;

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		// create the Address object
		Address address = new Address("HSR Layout");
		
		// create the original object
		Employee employee1 = new Employee("Alpha", address);
		
		// create a deep clone of the original object
		Employee employee2 = employee1.clone();
		
		// change the area using the cloned object
		employee2.getAddress().setArea("Whitefield");
		
		// false, because both Employee objects are in different memory locations
		System.out.println(employee1 == employee2); // false
		
		// false, because both have their own Address object
		System.out.println(employee1.getAddress() == employee2.getAddress()); // false
		
		// HSR Layout, the original object is not affected
		System.out.println(employee1.getAddress().getArea());
	}
}
