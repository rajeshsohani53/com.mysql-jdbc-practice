package com.multithreading.joinMethod;

public class JoinMethodExample extends Thread{
  public void run()
  {
	  System.out.println(Thread.currentThread().getName());
	  for(int i=1;i<=5;i++)
	  {
		  System.out.println(i);
		  try {
			Thread.currentThread().sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	  }
  }
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	//	Thread.currentThread().start();
		JoinMethodExample t1=new JoinMethodExample();
		JoinMethodExample t2=new JoinMethodExample();
		JoinMethodExample t3=new JoinMethodExample();
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		t3.start();
		t3.join();
		System.out.println("Welcome to Join method");
		/*try {
			t2.join();
			t3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//t2.start();
		*/
		
	}

}
