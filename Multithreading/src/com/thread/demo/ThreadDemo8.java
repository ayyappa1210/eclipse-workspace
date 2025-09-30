package com.thread.demo;
class Table_A {
	public void printable(int n) {
		synchronized(this) {
			System.out.println("Thread Name:"+Thread.currentThread().getName());
			for(int i=1;i<=5;i++) {
				System.out.println(n * i);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					System.out.println(e);
				}
			}
		}
	}
}
class Thread3 extends Thread {
	private Table_A t;

	public Thread3(Table_A t,String threadName) {
		super(threadName);
		this.t = t;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t.printable(5);
	}
	
	
}
class Thread4 extends Thread {
	private Table_A t;

	public Thread4(Table_A t,String threadName) {
		super(threadName);
		this.t = t;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t.printable(6);
	}
	
	
}
public class ThreadDemo8 {
	public static void main(String[] args) {
		
		Table_A t = new Table_A();
		Thread3 t3 = new Thread3(t,"Thread3");
		Thread4 t4 = new Thread4(t,"Thread4");
		t3.start();
		t4.start();
		
	}

}
