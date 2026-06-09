package org.BaseLayer;

public class thiskeyworddemo3 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        thiskeyworddemo2 obj= new thiskeyworddemo2();
        obj.view();
        System.out.println(obj.hashCode());
        System.out.println(obj.toString());
        System.out.println(Integer.toHexString(obj.hashCode()));
        System.out.println("Main method started");

        String s="softtechclasses";

        String s1= new String("softtechclasses");

        String s2="softtechclasses";

        String s3=new String("softtechclasses");

        System.out.println(s);

        System.out.println(s1);

        System.out.println(s2);

        System.out.println(s3);

        System.out.println("-------------------------");

        System.out.println(s==s1);

        System.out.println(s==s2);

        System.out.println(s==s3);

        System.out.println(s1==s2);



        System.out.println("---------------------------");

        System.out.println(s.equals(s1));

        System.out.println(s.equals(s2));

        System.out.println(s.equals(s3));

        System.out.println(s1.equals(s2));

        System.out.println("main method ended");
    }
}

    