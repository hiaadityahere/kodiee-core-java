package com.multithreading.reentrantLock.introduction;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Resource {

	Lock lock = new ReentrantLock();
	
	void myMethod() {
		// critical section
		lock.lock();
		
		try {
			System.out.println(Thread.currentThread().getName() + " STARTED");
			
			// mimick that this critical section is doing some critical work
			try {
				Thread.sleep(2000); // critical section takes 2 sec to complete 
			} catch (Exception e) {}
			
			System.out.println(Thread.currentThread().getName() + " ENDED");
		} finally {
			lock.unlock();
		}
	}
}
