package com.thread.demo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class RunnableTask implements Runnable {
	private int taskNumber;

	public RunnableTask(int taskNumber) {
		super();
		this.taskNumber = taskNumber;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i <= 100; i+=20) {
			System.out.println(
					Thread.currentThread().getName() + " RunnbaleTask Number: " + taskNumber + " percent complete" + i);
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}

public class ThreadPoolTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numRunnableTask = 4;
		int threadPoolSize = 2;

		ExecutorService executerService = Executors.newFixedThreadPool(threadPoolSize);
		RunnableTask[] runnableTaks = new RunnableTask[numRunnableTask];
		for (int i = 0; i < numRunnableTask; i++) {
			runnableTaks[i] = new RunnableTask(i);
			executerService.execute(runnableTaks[i]);
		}
		executerService.shutdown();

	}

}
