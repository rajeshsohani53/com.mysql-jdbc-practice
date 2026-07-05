package com.multithreading;

public class Main_Showroom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tata tata=new Tata();
		Mahindra mahindra=new Mahindra();
		Hynudai hynudai=new Hynudai();
		
		
		Runnable r1=new Runnable()
				{
					public void run()
					{
						tata.display("NEXON");
					}
				};
		Thread t1=new Thread(r1);
		
		
		Runnable r2=new Runnable()
		{
			public void run()
			{
				mahindra.info("Thar");
			}
		};
		Thread t2=new Thread(r2);
		
		
		
		Runnable r3=new Runnable()
		{
			public void run()
			{
				hynudai.show("Creta");
			}
		};
		Thread t3=new Thread(r3);
		
		t1.start();
		t2.start();
		t3.start();
		
	}

}
