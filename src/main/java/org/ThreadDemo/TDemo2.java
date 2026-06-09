package org.ThreadDemo;

public class TDemo2 {
    public static void main(String[] args) {
        demo2 d2= new demo2();

        demo2 d3= new demo2();

        System.out.println("d2: "+d2.getState());

        System.out.println("d3: "+d3.getState());



        d2.start();

        System.out.println("d2: "+d2.getState());

        System.out.println("d3: "+d3.getState());

        d3.start();

        System.out.println("d2: "+d2.getState());

        System.out.println("d3: "+d3.getState());
    }}
