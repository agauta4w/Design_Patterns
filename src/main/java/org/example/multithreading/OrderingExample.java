package org.example.multithreading;


public class OrderingExample {

     static int x = 0;
     static boolean isTrue = false;
    public static void main(String[] args) {


        Thread t1 = new Thread(() -> {
            x = 1;
            isTrue = true;
        });

        Thread t2 = new Thread(() -> {
            if(isTrue){
                System.out.println("x = " + x);
            }
        });
        t1.start();
        t2.start();
    }
}
