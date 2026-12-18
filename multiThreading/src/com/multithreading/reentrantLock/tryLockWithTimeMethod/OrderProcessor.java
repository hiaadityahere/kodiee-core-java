package com.multithreading.reentrantLock.tryLockWithTimeMethod;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessor {

	Lock lock = new ReentrantLock();
	
	public void processOrder() {
		try {
			System.out.println(Thread.currentThread().getName() + " is trying to acquire the lock.");
			
			// wait for a maximum of 2 sec
			if (lock.tryLock(2, TimeUnit.SECONDS)) {
				try {
					System.out.println(Thread.currentThread().getName() + " acquired the lock.");
					
					System.out.println(Thread.currentThread().getName() + " started processing the order.");
					
					Thread.sleep(4000);
					
					System.out.println(Thread.currentThread().getName() + " completed order processing.");
				} finally {
					lock.unlock();
					
					System.out.println(Thread.currentThread().getName() + " released the lock.");
				}
			} else {
				System.out.println(Thread.currentThread().getName() + " could not acquire the lock within 2 sec.");
				
				System.out.println(Thread.currentThread().getName() + " is performing alternative work.");
			}
		} catch (InterruptedException e) {
			// handle exception
		}
	}
}
