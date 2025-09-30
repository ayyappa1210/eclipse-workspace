package com.thread.demo;

class CustomThread implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}

}

public class ThreadDemo2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Runnable r1 = new CustomThread();
		Runnable r2 = new CustomThread();

		Thread thread1 = new Thread(r1);
		Thread thread2 = new Thread(r2);
		thread1.setName("Custom-Thread-1");
		thread2.setName("Custom-Thread-2");

		thread1.start();
		thread2.start();

		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
		}

	}

}
