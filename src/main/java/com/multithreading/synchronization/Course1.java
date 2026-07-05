package com.multithreading.synchronization;

public class Course1 {
public Course1(int avilableSeats) {
		super();
		this.avilableSeats = avilableSeats;
	}


private int avilableSeats;

public int getAvilableSeats() {
	return avilableSeats;
}

public void setAvilableSeats(int avilableSeats) {
	this.avilableSeats = avilableSeats;
}


public synchronized void register(String studentName)
{
	if(avilableSeats>0)// read 
	{
		try
		{
			Thread.sleep(20);//20-nano seconds 
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		avilableSeats--;//write
		System.out.println("Granted --> "+ studentName+" SeatLeft: "+ avilableSeats);
		
	}else
	{
		System.out.println("Rejected "+studentName+" | Coursefull");
	}
}

}
