// prog 4.6: DoWhileExample.java
// A Java program for the do while repeat structure

import java.util.*;

public class DoWhileExample {

    public static void main(String args[]) {

        int value;
        double result;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("\nGive a positive or zero value:");
            value = sc.nextInt();
        } while (value < 0);

        result = Math.sqrt(value);
        System.out.println("\nThe square root is: " + result);

    } // End of the main method	

} // End of the class DoWhileExample 

