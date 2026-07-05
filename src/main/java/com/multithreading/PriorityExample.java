package com.multithreading;

//import jdk.javadoc.internal.doclets.formats.html.resources.standard;

public class PriorityExample  implements Runnable{
  public void run()
  {
	  System.out.println(Thread.currentThread().getName());
	  System.out.println(Thread.currentThread().getPriority());
  }
	public static void main(String[] args) {
		Runnable r1=new PriorityExample();
		Thread t1=new Thread(r1,"Pizza");
		t1.setPriority(9);
		
		Runnable r2=new PriorityExample();
		Thread t2=new Thread(r2,"Coffee");
		t2.setPriority(5);

		
		Runnable r3=new PriorityExample();
		Thread t3=new Thread(r3,"Water Bottel");
		t3.setPriority(6);
		
		t1.start();
		t2.start();
		t3.start();
		
		

	}

}
