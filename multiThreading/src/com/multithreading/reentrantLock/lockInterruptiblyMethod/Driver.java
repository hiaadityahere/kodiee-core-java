package com.multithreading.reentrantLock.lockInterruptiblyMethod;

public class Driver {

	public static void main(String[] args) throws InterruptedException {
		
		OrderProcessing orderProcessing = new OrderProcessing();
		
		Thread t1 = new Thread(orderProcessing::processOrder, "Thread-1");
		
		Thread t2 = new Thread(orderProcessing::processOrder, "Thread-2");
		
		t1.start();
		
		Thread.sleep(500);
		
		t2.start();
		
		Thread.sleep(1000);
		
		t2.interrupt();
	}
}
