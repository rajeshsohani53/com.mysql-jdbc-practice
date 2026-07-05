package com.multithreading.synchronization.atclass;

public class Main {

    public static void main(String[] args) {

        ATM atm = new ATM();

        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    atm.withdraw(1500);
                }
            }
        };

        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    atm.deposit(700);
                }
            }
        };

        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();
    }
}