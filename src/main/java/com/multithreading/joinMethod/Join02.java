package com.multithreading.joinMethod;

public class Join02 {
	public static void display(int a,int b)
	{
		
		for(int i=a;i<=b;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Runnable r1=new Runnable() {
			
			@Override
			public void run() 
			{
				Thread.currentThread().getName();
				display(1, 5);
				
			}
		}; 
		Thread t1=new Thread(r1,"One");
		
		
		
Runnable r2=new Runnable() {
			
			@Override
			public void run() 
			{
				Thread.currentThread().getName();
				display(11,15);
				
			}
		}; 
		Thread t2=new Thread(r2,"Two");
		
		
		
		
		
Runnable r3=new Runnable() {
			
			@Override
			public void run() 
			{
				Thread.currentThread().getName();
				display(111,115);
				
			}
		}; 
		Thread t3=new Thread(r3,"Three");
		
		
		t1.start();
		t1.join(5000);
		t2.start();
		t2.join();
		t3.start();
		t3.join();
		
		
	}
}
/*Home work---------->demon thread*/
