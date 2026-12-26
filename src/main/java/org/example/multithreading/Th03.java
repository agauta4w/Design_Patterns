package org.example.multithreading;

public class Th03 {

    // yield() in Multithreading
    public static void main(String[] args) throws InterruptedException {

        //Thread.yield();
        // yield() method is willing to give cpu time
        // to some other thread with same priority to execute first

        // this is request which os might reject as cpu time distribution is decided by cpu and operating system

        // advantage is with scheduling
        Thread t1 = new Thread(() ->{
            for (int i = 0 ; i < 5 ; i++){
                System.out.println("T1: "+ i);
                Thread.yield();

            }
        });

        Thread t2 = new Thread(() -> {
            for (int j = 0; j < 5 ; j++){
                System.out.println("T2: "+ j);
            }
        });

//        t1.start();
//        t2.start();


        //------------------------------------------------------------------------------------------------//

        //t1.interrupt();
        // t1.interput() -> it means it gives signal to thread t1 to stop doing what its doing

        Thread t3 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()){
                System.out.println("Thread 3 is running");
            }
        });

        //t3.start();
        Thread.sleep(1);
        t3.interrupt();


        //Thread.setName() : to give custom name to our threads

        Thread t4 = new Thread(() -> System.out.println(Thread.currentThread().getName()));
        Thread t5 = new Thread(() -> System.out.println(Thread.currentThread().getName()));


        t4.setName("Custom Thread t4 : Ayush in line 50");
        t5.setName("Custom Thread t5 : Ayush in line 52");
        //t4.start();
        //t5.start();
        t4.setPriority(1);
        t5.setPriority(10);
        System.out.println(t4.getPriority());
        System.out.println(t5.getPriority());


/*     Thread Priority in java
       MAX_PRIORITY = 10
       NORMAL_PRIORITY = 5
       MIN_PRIORITY = 1

       Depends on OS
       - may respect priority
       - may respect partially
       - may not respect at all
 */

        /* Daemon Thread : Thread running in the background are called as Daemon Thread.

           In Java Thrads are divided in 2 types :

           1. User Thread
           2. Daemon Thread

          -- Daemon Threads stops immediately once main thread is completed.
          -- Garbage collection -- daemon thread based

         */

        Thread t6 = new Thread(() -> {
            while(true){
                System.out.println("Running...");
            }
        });

        t6.setDaemon(true);
        t6.start();
    }
}
