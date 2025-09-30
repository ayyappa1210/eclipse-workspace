package com.thread.demo;

class ThreadNameAndPriority implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
			System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
	}

}

public class ThreadDemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread thread1 = new Thread(new ThreadNameAndPriority());
		Thread thread2 = new Thread(new ThreadNameAndPriority());
		Thread thread3 = new Thread(new ThreadNameAndPriority());
		Thread thread4 = new Thread(new ThreadNameAndPriority());
		Thread thread5 = new Thread(new ThreadNameAndPriority());
		thread1.setName("Custom-Thread1");
		thread2.setName("Custom-Thread2");
		thread3.setName("Custom-Thread3");
		thread4.setName("Custom-Thread4");
		thread5.setName("Custom-Thread5");
		thread5.setPriority(10);
		thread4.setPriority(7);
		thread3.setPriority(5);
		thread2.setPriority(4);
		thread1.setPriority(2);

		thread5.start();
		thread4.start();
		thread3.start();
		thread2.start();
		thread1.start();
		System.out.println("Main Thread");
	}

}
