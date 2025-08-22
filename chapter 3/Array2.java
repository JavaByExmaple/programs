// prog 3.3: Array2.java
// A Java program that initializes the elements of an array
// and displays one of its elements

// import the JOptionPane class
import javax.swing.JOptionPane;

public class Array2 {

    // Main method starts executing a Java program
    public static void main(String args[]) {

        int arr[] = {6, 5, -2, 54, 18};	// array of integers
        String stringIndex;	// user-entered string
        int index;		// an integer

        stringIndex = JOptionPane.showInputDialog("Give an index ");
        index = Integer.parseInt(stringIndex);
        JOptionPane.showMessageDialog(null,
                "The array at the index " + index + " is : " + arr[index - 1]);
        System.exit(0);

    } // End of the main method

} // End of Table class

