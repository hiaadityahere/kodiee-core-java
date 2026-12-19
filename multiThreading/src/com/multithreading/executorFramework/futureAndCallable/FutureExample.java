package com.multithreading.executorFramework.futureAndCallable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		// executor framework
		// Executors is a utility class
		ExecutorService executor = Executors.newFixedThreadPool(2);

		Callable<String> task = () -> {
			System.out.println("Task started by: " + Thread.currentThread().getName());

			Thread.sleep(3000);

			return "Order processed successfully!";
		};

		Future<String> future = executor.submit(task);
		
		System.out.println("Main thread is executing...");
		
		// Main thread waits here
		String result = future.get();
		
		System.out.println("Result : " + result);
		
		System.out.println("Main thread continues execution...");
		

		// shutdown is mandatory otherwise
		// executor will always remain ON
		// and threads will be existed inside memory and consuming resources unnecessary 
		executor.shutdown();

	}

}
