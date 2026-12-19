package com.multithreading.executorFramework.futureAndCallable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExceptionInFuture {

	public static void main(String[] args) {
		

		// executor framework
		// Executors is a utility class
		ExecutorService executor = Executors.newFixedThreadPool(2);

		Future<Integer> future = executor.submit(() -> {
			return (10/0);
		});
		
		try {
			System.out.println(future.get());
		} catch (InterruptedException | ExecutionException e) {
			System.out.println("catched submit() exception!");
		}
		
		executor.shutdown();
	}
}
