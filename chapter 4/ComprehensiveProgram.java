// prog 4.9: ComprehensiveProgram.java
// A comprehensive Java program for chapter 3

import java.util.Scanner;

public class ComprehensiveProgram {

    public static void main(String args[]) {

        int i, choice, arr[];
        Scanner sc;

        arr = new int[5];
        sc = new Scanner(System.in);

        for (i = 0; i < 5; i++) {
            arr[i] = (int) (Math.random() * 10);
            System.out.print("arr[" + i + "] = " + arr[i] + "\n");
        }

        System.out.println();
        do {
            System.out.print("Make a choice (1- Squares  2- Cubes): ");
            choice = sc.nextInt();
        } while (choice != 1 && choice != 2);

        System.out.println();

        if (choice == 1) {
            for (i = 0; i < 5; i++) {
                arr[i] = (int) Math.pow(arr[i], 2);
                System.out.print("arr[" + i + "] = " + arr[i] + "\n");
            }
        } else {
            for (i = 0; i < 5; i++) {
                arr[i] = (int) Math.pow(arr[i], 3);
                System.out.print("arr[" + i + "] = " + arr[i] + "\n");
            }
        }

    } // End of the main method

} // End of the class ComprehensiveProgram

