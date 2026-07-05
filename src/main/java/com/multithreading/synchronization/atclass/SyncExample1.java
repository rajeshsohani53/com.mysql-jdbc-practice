package com.multithreading.synchronization.atclass;

public class SyncExample1 {
	public synchronized void display(int a,int b) throws InterruptedException
	{
		System.out.println(Thread.currentThread().getName());
		for(int i=1;i<=b;i++)
		{
			Thread.sleep(1000);
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		SyncExample1  obj=new SyncExample1 ();
		Runnable r1=new Runnable() {
			
			@Override
			public void run() {
				try {
					obj.display(0, 4);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		};
		Thread t=new Thread(r1,"one");
		
		
		
		Runnable r2=new Runnable() {
			
			@Override
			public void run() {
				try {
					obj.display(11, 14);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		};
		Thread t2=new Thread(r2,"two");
		
		
		
		
		
		
Runnable r3=new Runnable() {
			
			@Override
			public void run() {
				try {
					obj.display(101, 105);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		};
		Thread t3=new Thread(r3,"three");
		t.start();
		t2.start();
		t3.start();
		
		
		
		
	
		
		
	}
}
