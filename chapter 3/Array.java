// prog 3.2: Array.java
// A Program that initializes an array and displays
// one of its elements

// import the JOptionPane class
import javax.swing.JOptionPane;

public class Array {
    // Main method starts executing a Java program

    public static void main(String args[]) {

        int arr[];			// array of integers
        String stringIndex;	// user-entered string
        int index;		// an integer

        arr = new int[5];     // memory allocation of 5 integers
        arr[0] = 6;
        arr[1] = 5;
        arr[2] = -2;
        arr[3] = 54;
        arr[4] = 18;
        stringIndex = JOptionPane.showInputDialog("Give an index");
        index = Integer.parseInt(stringIndex);
        JOptionPane.showMessageDialog(null,
                "The array at the index " + index + " is : " + arr[index - 1]);
        System.exit(0);

    } // End of the main method

} // End of Table class

