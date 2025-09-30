package com.thread.demo;

class MyThread extends Thread {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}

}

public class ThreadDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyThread thread1 = new MyThread();
		MyThread thread2 = new MyThread();

		thread1.setName("Custom Thread1");
		thread2.setName("Custom Thread2");

		thread1.start();
		thread2.start();

		for (int i = 0; i < 5; i++) {

			System.out.println(Thread.currentThread().getName());
		}
	}

}
