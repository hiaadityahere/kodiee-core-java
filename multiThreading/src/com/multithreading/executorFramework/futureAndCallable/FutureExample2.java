package com.multithreading.executorFramework.futureAndCallable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample2 {

	public static void main(String[] args) {

		// executor framework
		// Executors is a utility class
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		Future<Integer> future = executor.submit(() -> {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// handle exception
			}
			return 10;
		});
		
		try {
			System.out.println(future.get());
		} catch (InterruptedException | ExecutionException e) {
			// handle execption
		}


		// shutdown is mandatory otherwise
		// executor will always remain ON
		// and threads will be existed inside memory and consuming resources unnecessary 
		executor.shutdown();

	}

}
