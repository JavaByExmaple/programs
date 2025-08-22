// prog 3.4: Incrementation.java
// A Java program to show the use of incrementation 

public class Incrementation {

    // Main method starts executing a Java program
    public static void main(String args[]) {

        int x, y;		// two integers

        x = 9;
        System.out.println("x = " + x);

        y = ++x - 5;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        x = 9;
        System.out.println("\nx = " + x);

        y = x++ - 5;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

    } // End of the main method
} // End of the Incrementation class

