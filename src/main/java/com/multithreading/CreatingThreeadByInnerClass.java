package com.multithreading;

public class CreatingThreeadByInnerClass {

	public static void main(String[] args) {
		System.out.println("running");
		Runnable r=new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("Mahi hoon DOn");
				
			}
			
		};
		Thread t1=new Thread(r,"Don");
		
		
		Runnable r1=new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("MAIN HUN DON");
				
			}
		};
		
		Thread t2=new Thread(r1,"Khalnayak");

		
		Runnable r2=new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("MAIN HUN DON");
				
			}
		};
		
		Thread t3=new Thread(r1,"Khalnayak");
		t1.start();
		t2.start();
		t3.start();

		
		
		
	}

}
