// prog 5.5: Factoriel.java
// A program calling the recursive factorial method

import java.util.Scanner;

public class Factorial {

    public static void main(String args[]) {
        long number, fact;
        Scanner sc = new Scanner(System.in);
        System.out.println("\n Give the value of number: ");
        number = sc.nextInt();
        fact = factorial(number);
        System.out.println("\n" + number + "! = " + fact);
    } // // End of the main method

    static long factorial(long number) {
        if (number == 1 || number == 0) // stop condition
        {
            return 1;
        } else {
            return number * factorial(number - 1);
        }
    } // End of the Factorial method

} // End of the Factorial class

