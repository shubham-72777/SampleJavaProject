package org.BaseLayer;

public class NonPrimitivearray {
    String name;
    int yop;
    double percentage;

    public NonPrimitivearray(String name, int yop, double percentage) {
        this.name = name;
        this.yop = yop;
        this.percentage = percentage;
    }

    public String m1() {
        return (name + " " + yop + " " + percentage);
    }



            public static void main(String[] args) {
                NonPrimitivearray obj[] = new NonPrimitivearray[2];
                obj[0] = new NonPrimitivearray("shubham", 2013, 90.1);
                obj[1] = new NonPrimitivearray("shubhamG", 2014, 9.1);
                System.out.println("Student information ");

                System.out.println(obj[1].m1());

            }
        }



