package com.multithreading.synchronization;

public class SeatDemo {
  public static void main(String[] args) throws InterruptedException {
	 Course1 course1=new Course1(1);
	 String[] students= {"Raj", "Atharv", "Shravantini", "Sakshi", "Aakash"};
	 //here we are using the register without the thread means one by one okay
	 
	 Thread[] thread=new Thread[students.length];
	 
	 for(int i=0;i<thread.length;i++)
	 {
		 	final String name=students[i];
		 	//course1.register(name);
		 	thread[i]=new Thread(()->course1.register(name));
	 }
	 
	 for(Thread t:thread)
	 {
		 t.start();
	 }
	 for(Thread t:thread)
	 {
		t.join();
	 }
	 System.out.println("FINAL seats left: " + course1.getAvilableSeats());
	 
	 
	/* for(String std:students)
	 {
		 course1.register(std);
	 }
	 System.out.println(" ");
	 System.out.println("final seat avilable is "+course1.getAvilableSeats());
	 System.out.println(" ");*/
  
  }
}
