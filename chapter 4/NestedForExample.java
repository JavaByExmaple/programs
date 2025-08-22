// prog 4.7: NestedForExample.java
// A Java program for the FOR loop 

public class NestedForExample {

    // Main method starts the execution of a Java program
    public static void main(String args[]) {

        for (int y = 1; y < 10; ++y) {
            int x = 1;
            while (x < 11) {
                System.out.printf("%4d", y * x);
                x = x + 1;
            }
            System.out.println();
        }

    } // End of the main method

} // End of the NestedForExample class

