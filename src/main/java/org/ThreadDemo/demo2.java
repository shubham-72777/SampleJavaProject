package org.ThreadDemo;

public class demo2 extends Thread {
    public void run() {

        String st=Thread.currentThread().getName();

        System.out.println("st "+st);
        System.out.println("Thread is Started");
    }
}
