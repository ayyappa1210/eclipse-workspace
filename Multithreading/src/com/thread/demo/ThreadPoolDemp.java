package com.thread.demo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class WorkerThread implements Runnable {

	private String mesaage;

	public WorkerThread(String mesaage) {
		super();
		this.mesaage = mesaage;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName() + "(start) message=" + mesaage);
		processMessage();
		System.out.println(Thread.currentThread().getName() + " (END)");

	}

	private void processMessage() {
		// TODO Auto-generated method stub
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

public class ThreadPoolDemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService service = Executors.newFixedThreadPool(3);
		for (int i = 0; i < 10; i++) {
			WorkerThread workerThread = new WorkerThread("Hello" + i);
			service.execute(workerThread);

		}
		service.shutdown();
		while (!service.isTerminated()) {

		}
		System.out.println("Finished All Threads");

	}

}
