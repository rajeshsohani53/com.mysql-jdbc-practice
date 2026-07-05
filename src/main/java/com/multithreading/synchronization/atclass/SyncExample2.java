package com.multithreading.synchronization.atclass;

public class SyncExample2 {
	public static void info(int a ,int b) throws InterruptedException
	{
		String tala_chabi="lock hai ye";
		System.out.println("main thread info hu re");
		System.out.println("Starting ");
		synchronized(tala_chabi)
		{
			for(int i=a;i<=b;i++)
			{
				Thread.sleep(1000);
				System.out.println(i);
			}
		}
		System.out.println("Ending ");
		System.out.println("Finished");
	}
	public static void main(String[] args) {
		Runnable r1=new Runnable() {
			public void run() {
			   try {
				info(1,5);
			   } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			   }	
			}
		};
		Thread t1=new Thread(r1,"one");
		
		Runnable r2=new Runnable() {
			
			@Override
			public void run() {
				try {
					info(11,15);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		};
		Thread t2=new Thread(r2,"Two");
		
		
		Runnable r3=new Runnable() {
			
			@Override
			public void run() {
			try {
				info(101,105);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
			}
		};
		
		Thread t3=new Thread(r3,"Three");
		
		
		t1.start();
		t2.start();
		t3.start();
		
	}
}
