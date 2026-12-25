package org.example.multithreading;

public class Th02 implements Runnable {
    public static void main(String[] args) {
        Thread t1 = new Thread(() ->
        {for (int i =0; i <=100; i++){
            if(i%2 == 0){
                System.out.println(i+ " " + Thread.currentThread().getName());
            }
        }});

        Thread t2 = new Thread(() ->{
        for (int i =0; i <=100; i++){
            if(i%2 != 0){
                System.out.println(i+ " " + Thread.currentThread().getName());
            }
        }});
        t2.start();

        Th02 threaddd = new Th02();
        Thread t3 = new Thread(threaddd);
        t3.start();



        Thread t4 = new Thread(() -> System.out.println("Traditional Thread is running"));
        t4.start();

//        try{
//            Thread.sleep(5000);
//        } catch (InterruptedException e){}

        t1.start();
        Thread t5 = new Thread(() -> System.out.println("lambda thread is running"));
        t5.start();
    }

    @Override
    public void run() {
        System.out.println("Trying to write without lambda function : " + Thread.currentThread().getName());
    }
}
