package org.BaseLayer;

public class Stringtesting {
    public static void main(String[] args) {
        String name = "india";
        String name1 = new String("india");
        System.out.println(name + "stored in constant pool area present inside heap memory and Duplicate are  not allowed inside constant pool area");
        System.out.println(name.equals(name1));
        System.out.println(name1);
    }
}
