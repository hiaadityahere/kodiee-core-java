package com.reentrantLock.multipleLocks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessor {

	ReentrantLock lock = new ReentrantLock();
	
	public void processOrder() {
		
		// critical section
		// first lock
		lock.lock();
		
		try {
			System.out.println("Order processing Started................");
			System.out.println("\nFirst lock acquired.");
			System.out.println("Hold count: " + lock.getHoldCount());
			
			//second lock
			lock.lock();
			
			System.out.println("\nSecond lock acquired.");
			System.out.println("Hold count: " + lock.getHoldCount());
			
			// third lock
			lock.lock();
			
			System.out.println("\nThird lock acquired.");
			System.out.println("Hold count: " + lock.getHoldCount());
			
			// mimick that this critical section is doing some critical work for 2 sec
			Thread.sleep(2000);
			
			System.out.println("Order processing completed.\n");
			
			// remove third lock
			lock.unlock();
			
			System.out.println("\nThird unlock executed.");
			System.out.println("Hold count: " + lock.getHoldCount());
			
			// remove second lock
			lock.unlock();
			
			System.out.println("\nSecond unlock executed.");
			System.out.println("Hold count: " + lock.getHoldCount());
			
		} catch (InterruptedException e) {
			// handle exception
		}
		finally {
			// remove second lock
			lock.unlock();
			
			System.out.println("\nFirst unlock executed.");
			System.out.println("Hold count: " + lock.getHoldCount());
		}
	}
}
