package com.executor.demo;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
		System.out.println("Scheduling task at: " + System.currentTimeMillis());

		// Ruunable Task

		Runnable task = () -> {
			System.out.println("one time task after 2 seconds executed at: " + System.currentTimeMillis());
		};

		// 1. Schedule a one-time task after 2 seconds

		ScheduledFuture <?> fixedRateFuture = scheduler.schedule(task, 2, TimeUnit.SECONDS);

		ScheduledFuture <?> fixedDelayFeature = scheduler.scheduleAtFixedRate(() -> {
			System.out.println("Fixed Rate task - running at " + System.currentTimeMillis() + " On Thread: "
					+ Thread.currentThread().getName());
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				Thread.currentThread().interrupt();
			}
		}, 1, 3, TimeUnit.SECONDS);
		
		  // Let the tasks run for a bit
        try {
            Thread.sleep(10000); // Keep main thread alive for 10 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
     // Shut down the scheduler
        System.out.println("\nShutting down scheduler...");
        fixedRateFuture.cancel(false);
        fixedDelayFeature.cancel(false); // stops repeating tasks
        
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                System.err.println("Scheduler did not terminate in time. Forcing shutdown.");
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.err.println("Awaiting termination interrupted: " + e.getMessage());
            scheduler.shutdownNow();
        }
        System.out.println("Scheduler shut down.");

	}

}
