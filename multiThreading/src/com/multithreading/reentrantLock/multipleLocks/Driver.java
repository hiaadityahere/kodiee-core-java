package com.multithreading.reentrantLock.multipleLocks;

public class Driver {

	public static void main(String[] args) {
		
		OrderProcessor orderProcessor = new OrderProcessor();
		
		Thread t1 = new Thread(() -> {
			long startTime = System.currentTimeMillis();
			
			orderProcessor.processOrder();
			
			long endTime = System.currentTimeMillis();
			
			System.out.println("\nTotal execution time: " + (endTime - startTime) + " ms");
		}, "Thread-1");

		t1.start();
	}

}
