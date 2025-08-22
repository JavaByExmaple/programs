// prog 9.1: BasicInformation.java
// A Java program to display some basic information about a file

import java.io.*;

public class BasicInformation {

    public static void main(String args[]) {
        File theFile = new File("employees.txt");

        System.out.println("exists returns " + theFile.exists());
        System.out.println("canRead returns " + theFile.canRead());
        System.out.println("length returns " + theFile.length());
        System.out.println("absolutePath returns " + theFile.getAbsolutePath());
    }
} // End

