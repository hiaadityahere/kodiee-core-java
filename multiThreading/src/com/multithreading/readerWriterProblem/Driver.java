package com.multithreading.readerWriterProblem;

public class Driver {

	public static void main(String[] args) {
		
		SharedResource resource = new SharedResource();
		
		// three reader threads
		Thread r1 = new Thread(resource::read, "Reader Thread-1");
		Thread r2 = new Thread(resource::read, "Reader Thread-2");
		Thread r3 = new Thread(resource::read, "Reader Thread-3");
		
		// three writer threads
		Thread w1 = new Thread(() -> resource.write(5), "Writer Thread-1");
		Thread w2 = new Thread(() -> resource.write(7), "Writer Thread-2");
		Thread w3 = new Thread(() -> resource.write(9), "Writer Thread-3");
		
		r1.start();
		r2.start();
		r3.start();
		w1.start();
		w2.start();
		w3.start();

	}

}
