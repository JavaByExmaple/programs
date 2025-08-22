// prog 2.8: SquareGraphic.java
// A Java program computing the square of a number

// import the JOptionPane class
import javax.swing.JOptionPane;

public class SquareGraphic {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        String numberString;    // string input by the user
        int number;        // the integer number
        int square;        // the square to display

        numberString = JOptionPane.showInputDialog("Give a number");
        number = Integer.parseInt(numberString);
        square = number * number;
        JOptionPane.showMessageDialog(null, " The square of the number is: " + square, "Result", JOptionPane.PLAIN_MESSAGE);
        System.exit(0);

    } // End of the main method

} // End of the SquareGraphic class

