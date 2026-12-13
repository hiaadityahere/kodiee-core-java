/**
 * Here, we are using tryLock() to attempt lock acquisition without waiting.
 * 
 * If the lock is unavailable then, the thread performs some alternative work
 * instead of waiting for the lock. 
 * 
 * We have also implemented a retry mechanism (while loop) so that the thread can attempt to acquire
 * the lock again.
 */

package com.multithreading.reentrantLock.tryLockMethod;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessor1 {

	Lock lock = new ReentrantLock();

	public void processOrder() {

		while (true) {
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
				break;
			} else {
				System.out.println(Thread.currentThread().getName() + " could not acquired the lock.");

				// perform some alternative work

				// mimick that this section is doing some work for 1 sec
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// handle excpetion
				}

				System.out.println(Thread.currentThread().getName() + " is performing some alternative work.");
			}
		}
	}

}
