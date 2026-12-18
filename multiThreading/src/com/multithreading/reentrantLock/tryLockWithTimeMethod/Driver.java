package com.multithreading.reentrantLock.tryLockWithTimeMethod;

public class Driver {

	public static void main(String[] args) {

		OrderProcessor orderProcessor = new OrderProcessor();

		Thread t1 = new Thread(() -> orderProcessor.processOrder(), "Thread-1");

		Thread t2 = new Thread(() -> orderProcessor.processOrder(), "Thread-2");

		t1.start();

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// handle exception
		}

		t2.start();
	}
}
