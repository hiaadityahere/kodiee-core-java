package com.multithreading.reentrantLock.tryLockMethod;

public class Driver1 {

	public static void main(String[] args) {
		OrderProcessor1 orderProcessor = new OrderProcessor1();

		Thread t1 = new Thread(() -> orderProcessor.processOrder(), "Thread-1");

		Thread t2 = new Thread(() -> orderProcessor.processOrder(), "Thread-2");

		t1.start();
		t2.start();

	}

}
