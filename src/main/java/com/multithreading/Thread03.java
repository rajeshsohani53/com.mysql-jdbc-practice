package com.multithreading;

public class Thread03 implements Runnable {
	public void run() {
		System.out.println(Thread.currentThread().getName());

	}

	public static void main(String[] args) {
		Runnable r1 = new Thread03();
		Thread t1 = new Thread(new Thread03(), "singham");

		Runnable r2 = new Thread03();
		Thread t2 = new Thread(r2, "Sooryanshim");

		Runnable r3 = new Thread03();
		Thread t3 = new Thread(r3, "Cars");
		// Thread t1=new Thread(new Thread03(),"singham");
		t1.start();
		t2.start();
		t3.start();

	}

}
