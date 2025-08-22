// prog 4.1: IfExample.java
// A Java program for the if selection structure

import java.util.Scanner;

public class IfExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        System.out.print("\nType an integer : ");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        if (x > 0) {
            System.out.println("The integer is positive");
        }

        System.out.println("\nThe end");

    } // end of the main method

} // end of the IfExemple class

