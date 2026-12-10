package org.example.multithreading;

public class ThreadLifecycle {
    public static void main(String[] args) {

        //first stage of thread : NEW

        Thread mainThread = Thread.currentThread();
        Thread t1 = new Thread(() -> {
            System.out.println("Name of current thread is : " + Thread.currentThread().getName());
            //waiting stage of thread : TIMED_WAITING
            System.out.println("Main thread state is " + mainThread.getState());
        });


        System.out.println(t1.getState());

        //second stage of thread : RUNNABLE

        t1.start();
        System.out.println(t1.getState());

        //third stage of thread : TERMINATED
        try{
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println(t1.getState());


    }
}
