package com.thread.demo;

class ThreadTwice implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
	}

}

public class ThreadDemo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r = new ThreadTwice();
		Thread thread = new Thread(r);
		thread.start();
		thread.start();

	}

}
