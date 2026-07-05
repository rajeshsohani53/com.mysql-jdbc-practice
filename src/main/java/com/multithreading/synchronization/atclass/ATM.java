package com.multithreading.synchronization.atclass;

public class ATM {

    int balance = 5000;

    public  synchronized  void withdraw(int amount) {

    	
    	if(balance<amount)
    	{
    		System.out.println("Insufficient balance ");
    		try
        	{
        		wait();
        	}catch(Exception e) {
        		e.printStackTrace();
        	}
    	}
        balance = balance - amount;
        System.out.println("Withdraw Amount: " + amount +
                           " | Balance: " + balance);
    }

    public synchronized void  deposit(int amount) {

    	notify();
        balance = balance + amount;
        System.out.println("Deposit Amount: " + amount +
                           " | Balance: " + balance);
    }
}