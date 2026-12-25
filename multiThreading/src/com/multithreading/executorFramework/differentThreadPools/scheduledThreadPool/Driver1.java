package com.multithreading.executorFramework.differentThreadPools.scheduledThreadPool;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Driver1 {
	public static void main(String[] args) {
		// executor framework
		// only one thread creates
		// this thread is responsible for all the tasks
		ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

		// number of tasks = 5
		for (int i = 1; i <= 5; i++) {
			int taskId = i;

			executor.scheduleAtFixedRate(() -> {
				System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
			}, 3, 2, TimeUnit.SECONDS);

		}

		// shutdown is mandatory otherwise
		// executor will always remain ON
		// and threads will be existed inside memory and consuming resources unnecessary
//		executor.shutdown();

	}
}
