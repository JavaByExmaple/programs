// prog 2.7: Square.java
// A Java program computing the square of a number

// import the Scanner class
import java.util.Scanner;

public class Square {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        Scanner input;
        int number;        // the integer number
        int square;        // the square to display

        System.out.print("Give a number: ");
        input = new Scanner(System.in);
        number = input.nextInt();
        square = number * number;
        System.out.print("The square of the number is: " + square);

    } // End of the main method

} // End of the Square class

