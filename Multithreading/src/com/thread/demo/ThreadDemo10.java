package com.thread.demo;

class UserThread implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 10; i++) {
			System.out.println(Thread.currentThread().getName() + "-" + i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}

class DaemonThread implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 10; i++) {
			System.out.println(Thread.currentThread().getName() + "-" + i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

public class ThreadDemo10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r1 = new UserThread();
		Runnable r2 = new DaemonThread();
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);

		t1.setName("User-Thread");

		t2.setName("Daemon-Thread");
		t2.setDaemon(true);
		t1.start();

		t2.start();
		System.out.println(t2.isDaemon());

	}

}
