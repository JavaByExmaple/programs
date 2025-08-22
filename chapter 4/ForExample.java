// prog 4.5: Example_for.java
// A Java program for the FOR loop 

import java.util.*;

public class ForExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        int n, i, x, theSum;

        System.out.print("\nHow many values do you want to sum : ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        theSum = 0;

        for (i = 1; i <= n; i++) {
            System.out.print("\nGive a value: ");
            x = sc.nextInt();
            theSum = theSum + x;
        }

        System.out.println("\n the sum is : " + theSum);

    } // End of the main method

} // End of the Example_while class

