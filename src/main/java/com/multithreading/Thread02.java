package com.multithreading;

public class Thread02 implements Runnable{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		System.out.println("i am thread");

	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		

		Thread t1=new Thread(new Thread02());
		t1.start();

		Thread t2=new Thread(new Thread02() );
		t2.start();

		Thread t3=new Thread(new Thread02() );
		t3.start();

		Thread t4=new Thread(new Thread02() );
		t4.start();

	}

}
