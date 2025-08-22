// prog 4.3: SwitchExample.java
// A Java program for the switch statement

import java.util.Scanner;

public class SwitchExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        int x;
        double y;
        char operation;

        System.out.print("\n Give an integer: ");
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();

        System.out.print("\n To get the root, type 'r'");
        System.out.print("\n To get the square, type 'c'");
        System.out.print("\n To get the double, type 'd'");

        System.out.print("\n Give an operation : ");
        operation = sc.next().charAt(0);

        switch (operation) {

            case 'r': {
                y = Math.sqrt(x);
                System.out.println("\n The square root is " + y);
            }
            break;

            case 'c': {
                y = Math.pow(x, 2);
                System.out.println("\n The square is " + y);
            }
            break;

            case 'd': {
                y = x * 2;
                System.out.println("\n The double is " + y);
            }
            break;

            default: {
                System.out.println("\n Invalid Operation ");
            }

        } // End of the switch statement

    } // End of the main method

} // End of the class SwitchExample


