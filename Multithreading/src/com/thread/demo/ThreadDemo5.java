package com.thread.demo;

class ThreadJoin implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 10; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}

}

public class ThreadDemo5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread t1 = new Thread(new ThreadJoin());
		Thread t2 = new Thread(new ThreadJoin());
		Thread t3 = new Thread(new ThreadJoin());

		t1.start();
		t1.join();
		System.out.println(t1.getState());
		t2.start();
		t2.join();
		System.out.println(t1.getState());
		t3.start();
	}

}
