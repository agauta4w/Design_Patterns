package org.example.multithreading;

public class Bank {

    // this class is example of custom lock logic where we can create object of Object class as use
    //synchronized block so that 2 thread can work at a time without creating multiple object of that class.

    public static void main(String[] args) {

        Bank b1 = new Bank();

        Thread t1 = new Thread(
                () -> b1.deposit()
        );

        Thread t2 = new Thread(
                () -> b1.withdraw()
        );

        t1.start();
        t2.start();
    }

    Object lock1 = new Object();
    Object lock2 = new Object();

     void deposit(){
         synchronized (lock1) {
             System.out.println("Deposit logic  : ");
             try {
                 Thread.sleep(2000);
             } catch (Exception e) {
                 throw new RuntimeException(e);
             }
         }
    }

     void withdraw(){
         synchronized (lock2) {
             System.out.println("Withdraw logic : ");
             try {
                 Thread.sleep(2000);
             } catch (Exception e) {
                 throw new RuntimeException(e);
             }
         }
    }
}
