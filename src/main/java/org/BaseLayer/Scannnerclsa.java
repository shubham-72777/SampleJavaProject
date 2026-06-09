package org.BaseLayer;

import java.util.Scanner;

public class Scannnerclsa {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int day =  scan.nextInt();
         switch(day){
            case 1:
                System.out.println("Today is monday");
                break;
             case 2:
                 System.out.println("Today is tuesday");
                 break;

             case 3:
                 System.out.println("Today is wednsday");
                 break;
             default:
                 System.out.println("Dialed is wrong day number");
        }
    }
}
