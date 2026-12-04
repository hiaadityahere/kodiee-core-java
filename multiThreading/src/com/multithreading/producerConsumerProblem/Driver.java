package com.multithreading.producerConsumerProblem;

public class Driver {

	public static void main(String[] args) {
		
		int bufferSize = 3;
		SharedResource sharedResource = new SharedResource(bufferSize);
		
		// create Producer thread using lambda expression
		Thread producerThread = new Thread(() -> {
			for (int i=0; i<6; i++) {
				try {
					sharedResource.produce(i);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}, "Producer-Thread");
		
		// create Consumer thread using lambda expression
		Thread consumerThread = new Thread(() -> {
			for (int i=0; i<6; i++) {
				try {
					sharedResource.consume();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}, "Consumer-Thread");
		
		producerThread.start();
		consumerThread.start();
		
	}
}
