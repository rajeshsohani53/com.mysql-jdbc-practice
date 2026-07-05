package com.multithreading;

public class SleepMethodExample01 extends Thread {

    @Override
    public void run() {

        System.out.println("Thread Started : " + Thread.currentThread().getName());

        for (int i = 1; i <= 5; i++) {
        	
        	
        	/*for(int k=5;k)
        	{
        		
        	}*/

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();

            try {
                Thread.sleep(500); // Sleep for 500 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Thread Ended : " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {

        SleepMethodExample01 o1 = new SleepMethodExample01();
        SleepMethodExample01 o2 = new SleepMethodExample01();
        SleepMethodExample01 o3 = new SleepMethodExample01();

//        o1.start();
  //      o2.start();
        o3.start();
    }
}