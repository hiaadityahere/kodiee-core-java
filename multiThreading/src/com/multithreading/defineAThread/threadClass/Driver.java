package com.multithreading.defineAThread.threadClass;

//step-1 : Create a class that extends the Thread class
class MyThread extends Thread {

	// step-2 : Override the run() method of the Thread class.
	@Override
	public void run() {
		
		// step-3 : Inside the run() method, write the task/code that the thread should execute.
		System.out.println(" Executing run method...");
		
		System.out.println("MyThread -> Who is executing this line : [" + Thread.currentThread().getName() + "] Thread");
		
	}
	
}

public class Driver {

	public static void main(String[] args) {
		
		System.out.println(" [main] STARTED");
		
		// step-4 : Create an instance of the class that extends the Thread class.
		MyThread t = new MyThread();
		
		// step-5 : Call the start() method on the Thread object to start a new thread.
		t.start(); // calls run() method
		
		System.out.println("main method() -> Who is executing this line : [" + Thread.currentThread().getName() + "] Thread");
		
		System.out.println(" [main] ENDED");
		
		// can create multiple thread -> execution order is not predictable
		/*
		MyThread t1 = new MyThread();
		t1.start();
		
		MyThread t2 = new MyThread();
		t2.start();
		
		MyThread t3 = new MyThread();
		t3.start();
		*/
	}

}
