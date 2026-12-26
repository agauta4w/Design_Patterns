package org.example.multithreading;

public class RaceCondition   {

    /* Race Condition:  A race condition in Java occurs when two or more threads
    access shared mutable data simultaneously and try to modify it,
    causing the final outcome to depend on the unpredictable timing of thread execution

    • Read-Modify-Write. Multiple threads read a shared value, compute a new value, and write it back.
      Because operations like count++ actually execute in three distinct steps (read, increment, write),
      two threads reading the same initial value can overwrite each other's updates, resulting in lost data.
    • Check-Then-Act. A thread checks a condition (e.g., if (!map.containsKey(key))) and acts based
      on that check (e.g., map.put(key, value)). Another thread can alter the state between the check and
      the action, invalidating the first thread's assumption.

     */


    /* Critical Section : A critical section is the part of a program where processes or threads access or modify shared
     resources—like memory, global variables, files, or databases—and only one should run inside it at a time to avoid
     race conditions and data corruption.
    */

    public static void main(String[] args) throws InterruptedException {


        Counter c1 = new Counter();

        Thread t1 = new Thread(() ->
        {for(int i =0; i <=10000 ; i++){
            c1.increment();
        }
        });
        Thread t2 = new Thread(()-> {for(int i =0; i <=10000 ; i++){
            c1.increment();
        }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c1.count);
    }

}
