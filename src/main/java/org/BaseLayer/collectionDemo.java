package org.BaseLayer;

import java.util.ArrayList;

public class collectionDemo {

    public static void main(String[] args) {
        ArrayList <String>aar= new ArrayList<String>();
       aar.add("shubham");
       aar.add("shubham2");
       aar.add(String.valueOf(2));
        System.out.println(aar.get(1));
        System.out.println(aar.size());

    }
}
