package com.multithreading.executorFramework.differentThreadPools.dynamicSizePool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Driver {

	public static void main(String[] args) {

		// executor framework
		// dynamic sized pool : it reuses the idle thread
		ExecutorService executor = Executors.newCachedThreadPool();

		// number of tasks = ten-lakhs
		for (int i = 1; i <= 1000000; i++) {
			int taskId = i;

			executor.submit(() -> {
				System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
			});

		}

		// shutdown is mandatory otherwise
		// executor will always remain ON
		// and threads will be existed inside memory and consuming resources unnecessary
		executor.shutdown();

	}

}
