package com.executor.demo;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

public class SimpleExecutorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExecutorService executor = Executors.newSingleThreadExecutor();

		Runnable task1 = () -> {
			System.out.println("Executing Task1 on Thread " + Thread.currentThread().getName());
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				Thread.currentThread().interrupt();
			}
		};

		Runnable task2 = () -> {
			System.out.println("Executing Task2 on Thread " + Thread.currentThread().getName());
		};
		System.out.println("Submitting tasks to the executor...");
		executor.execute(task1);
		executor.execute(task2);

		executor.shutdown();
		System.out.println("tasks Submitted");

	}

}
