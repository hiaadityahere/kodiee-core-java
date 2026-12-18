package com.multithreading.readerWriterProblem;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedResource {

	private int value = 0;

	ReadWriteLock rwLock = new ReentrantReadWriteLock();
	Lock rl = rwLock.readLock(); // shared
	Lock wl = rwLock.writeLock(); // exclusive

	public int read() {
		rl.lock();
		try {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// handle exception
			}
			System.out.println(Thread.currentThread().getName() + " reads value as: " + value);
			return value;
		} finally {
			rl.unlock();
		}
	}

	public void write(int newValue) {
		wl.lock();
		try {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// handle exception
			}
			value = newValue;
			System.out.println(Thread.currentThread().getName() + " changes value to: " + value);
		} finally {
			wl.unlock();
		}

	}
}
