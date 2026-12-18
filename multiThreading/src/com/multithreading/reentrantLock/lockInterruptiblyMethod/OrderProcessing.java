package com.multithreading.reentrantLock.lockInterruptiblyMethod;

import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessing {

	private ReentrantLock lock = new ReentrantLock();
	
	public void processOrder() {
		try {
			System.out.println(Thread.currentThread().getName() + " is waiting to acquire the lock.");
			
			lock.lockInterruptibly();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired the lock.");
				
				Thread.sleep(5000);
				
				System.out.println(Thread.currentThread().getName() + " is processing the order.");
			} finally {
				lock.unlock();
				
				System.out.println(Thread.currentThread().getName() + " releases the lock.");
			}
		} catch (InterruptedException e) {
			System.out.println(Thread.currentThread().getName() + " was interrupted while waiting for the lock.");
		}
	}
}
