// prog 9.2: DisplayEmployees.java
// A Java program to access a file

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DisplayEmployees {

    public static void main(String args[]) {
        try {
            File theFile = new File("employees.txt");
            Scanner theReader = new Scanner(theFile);
            while (theReader.hasNextLine()) {
                String data = theReader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("An error occurred.");
            ex.printStackTrace();
        } finally {
            theReader.close();
        }
    }
}  // End

