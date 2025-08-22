// prog 5.2: Maximum2.java
// A program calling the maximum method

import java.util.Scanner;

public class Maximum2 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int x, y, z, max;

        System.out.println("\nType the value of x: ");
        x = sc.nextInt();
        System.out.println("\nType the value of y: ");
        y = sc.nextInt();
        System.out.println("\nType the value of z: ");
        z = sc.nextInt();
        max = maximum(x, y, z);
        System.out.println("\nThe maximum is: " + max);
    } // End of the main method

    static int maximum(int a, int b, int c) {
        return Math.max(Math.max(a, b), c);
    } // End of the maximum method

} // End of the Maximum2 class

