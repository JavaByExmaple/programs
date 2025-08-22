// prog 4.4: WhileExample.java
// A Java program for the while loop 

import java.util.*;

public class WhileExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        int n, i, x, theSum;

        System.out.print("\n How many values do you want to sum: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        theSum = 0;
        i = 1;
        while (i <= n) {
            System.out.print("\nGive a value: ");
            x = sc.nextInt();
            theSum = theSum + x;
            i = i + 1;
        }

        System.out.println("\nThe sum is : " + theSum);

    } // End of the main method // End of the main method

} // End of the Example_while class

