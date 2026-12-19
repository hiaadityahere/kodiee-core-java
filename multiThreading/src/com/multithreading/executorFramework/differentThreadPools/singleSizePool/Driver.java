package com.multithreading.executorFramework.differentThreadPools.singleSizePool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Driver {

	public static void main(String[] args) {

		// executor framework
		// only one thread creates
		// this thread is responsible for all the tasks
		ExecutorService executor = Executors.newSingleThreadExecutor();

		// number of tasks = 5
		for (int i = 1; i <= 5; i++) {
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
