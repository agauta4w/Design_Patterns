package org.example.multithreading;

public class Student implements Runnable{
    @Override
    public void run() {
        System.out.println("In Student class: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.run();
        Th0 t2 = new Th0();
        t2.start();
    }
}

class Th0 extends Thread{

    @Override
    public void run(){
        System.out.println("In Th02 class : " + Thread.currentThread().getName() );
    }

}
