package com.multithreading.reentrantLock.introduction;

public class Driver {
	public static void main(String[] args) {

		Resource resource = new Resource();
		
		Thread t1 = new Thread(() -> resource.myMethod(), "Thread-1");
		Thread t2 = new Thread(() -> resource.myMethod(), "Thread-2");
		Thread t3 = new Thread(() -> resource.myMethod(), "Thread-3");
		Thread t4 = new Thread(() -> resource.myMethod(), "Thread-4");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}
}
