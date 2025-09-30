package com.thread.demo;
class Table_B {
	public synchronized static void printTable(int n) {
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
class MyThread5 extends Thread {

	

	@Override
	public void run() {
		// TODO Auto-generated method stub
		Table_B.printTable(3);
	}

}
class MyThread6 extends Thread {

	

	@Override
	public void run() {
		// TODO Auto-generated method stub
		Table_B.printTable(4);
	}

}
public class ThreadDemo9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyThread5 t5 = new MyThread5();
		MyThread6 t6 = new MyThread6();
		t5.start();
		t6.start();
	}

}
