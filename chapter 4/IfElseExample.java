// prog 4.2: IfElseExample.java
// A Java program for the if .. else selection structure

import java.util.*;

public class IfElseExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        int x;
        double y;

        System.out.print("\nType an integer: ");
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();

        if (x >= 0) {
            y = Math.sqrt(x);
            System.out.println("Its square root is: " + y);
        } else {
            System.out.println("Please provide a positive value");
        }

        System.out.println("\nThe end");

    } // end of the main method

} // end of the IfExemple class

