/**
 * Here, we are using tryLock() to attempt lock acquisition without waiting.
 * 
 * If the lock is available then, the thread acquires it and enters the critical section.
 * 
 * Otherwise, if tryLock() returns false, then the thread performs some alternative
 * work without waiting for the lock and this thread never retries to go for 
 * doing that critical again.
 */

package com.multithreading.reentrantLock.tryLockMethod;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessor {

	Lock lock = new ReentrantLock();
	
	public void processOrder() {
		
		// critical section
		if (lock.tryLock()) {
			try {
				System.out.println(Thread.currentThread().getName() + " acquired the lock.");
				
				System.out.println(Thread.currentThread().getName() + " started processing the order.");
				
				// mimick that this critical section is doing some critical work for 2 sec
				Thread.sleep(2000);
				
				System.out.println(Thread.currentThread().getName() + " completed order processing.");
				
			} catch (InterruptedException e) {
				// handle excpetion
			} finally {
				lock.unlock();
				
				System.out.println(Thread.currentThread().getName() + " released the lock.");
			}
		} else {
			System.out.println(Thread.currentThread().getName() + " could not acquired the lock.");
			
			System.out.println(Thread.currentThread().getName() + " is performing some alternative work.");
		}
	}
}
