package com.thread.demo;

class Table {
	public synchronized void printTable(int n) {
		System.out.println("Thread Name: " + Thread.currentThread().getName());
		for (int i = 1; i <= 5; i++) {
			System.out.println(n * i);
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println(e);
			}
		}
	}
}

class MyThread1 extends Thread {

	private Table t;

	public MyThread1(Table t, String threadName) {
		super(threadName);
		this.t = t;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t.printTable(5);
	}

}

class MyThread2 extends Thread {

	private Table t;

	public MyThread2(Table t, String threadName) {
		super(threadName);
		this.t = t;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t.printTable(50);
	}

}

public class ThreadDemo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Table t = new Table();
		MyThread1 thread1 = new MyThread1(t, "Thread1");
		MyThread2 thread2 = new MyThread2(t, "Thread2");
		thread1.start();
		thread2.start();

	}

}
