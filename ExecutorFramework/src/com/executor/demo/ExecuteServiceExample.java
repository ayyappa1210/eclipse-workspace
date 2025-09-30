package com.executor.demo;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecuteServiceExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExecutorService executorService = Executors.newFixedThreadPool(2);

		// submitting Runnable task and checking its status
		Future<?> futureRunnable = executorService.submit(() -> {
			System.out.println("Runnable task executing on thread " + Thread.currentThread().getName());

			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				Thread.currentThread().interrupt();
				System.out.println("Runnable task is interrupted");
			}

		});
		System.out.println("Runnable task finished");

		// submitting Callable task and getting a result
		Callable<String> callableTask = () -> {
			System.out.println("Callable task executing on thread " + Thread.currentThread().getName());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
				System.out.println("Callable task is interrupted");
			}
			System.out.println("Callable task is finished");
			return "Result from callable!";
		};

		Future<String> futureCallable = executorService.submit(callableTask);

		// check status & get results

		System.out.println("Is runnable task done? " + futureRunnable.isDone());
		System.out.println("Is callable task done? " + futureCallable.isDone());
		
		
		try {
			 // Get result from Callable (this will block until the task completes)
			String callableResult =futureCallable.get();
			System.out.println("Retrieved result from Callable: "+callableResult);
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Is runnable task done? " + futureRunnable.isDone());
		System.out.println("Is callable task done? " + futureCallable.isDone());
		
		System.out.println("Shutting down executor service");
		executorService.shutdown();
		
		try {
			// Wait for all tasks to complete or timeout
			if(!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
				System.out.println("Executor Service did not complete, forcing shutdown!");
				executorService.shutdownNow(); // Force shutdown if tasks didn't complete
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			System.err.println("Awaiting termination interrupted: " + e.getMessage());
            executorService.shutdownNow();
		}
		 System.out.println("ExecutorService shut down.");

	}

}
