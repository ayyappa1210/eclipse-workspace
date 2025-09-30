package com.thread.demo;

class MyThreadDemo implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

public class ThreadDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r1 = new MyThreadDemo();
		Runnable r2 = new MyThreadDemo();
		Thread thread1 = new Thread(r1);
		Thread thread2 = new Thread(r2);
		thread1.setName("Custom-Thread1");
		thread2.setName("Custom-thread2");
		thread1.start();
		thread2.start();

	}

}
