package org.example.multithreading;

public class Test {

    // In java each object has its own lock. If one thread acquire lock then other thread has to wait
    // this class shows example of same thing.

    public static void main(String[] args) throws InterruptedException{

        Test test = new Test();
        Test test2 = new Test();
        Thread t1 = new Thread(
                () -> {
                    try {
                        test.m1();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        Thread t2 = new Thread(
                () -> {
                    try {
                        test2.m2();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        t1.start();
        t2.start();
    }

    synchronized void m1() throws InterruptedException {
        System.out.println("Entered in m1 : ");

        try{
            Thread.sleep(2000);
        } catch (Exception _){
        }
        System.out.println("Exited m1 :");
    }

    synchronized void m2() throws InterruptedException {
        System.out.println("Entered in m2 : ");

        try{
            Thread.sleep(2000);
        } catch (Exception _){
        }
        System.out.println("Exited m2 :");
    }
}
