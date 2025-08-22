// prog 5.1: Maximum.java
// A program calling the maximum method

import java.util.Scanner;

public class Maximum {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int x, y, z, m;

        System.out.println("\nType the value of x: ");
        x = sc.nextInt();
        System.out.println("Type the value of y: ");
        y = sc.nextInt();
        System.out.println("Type the value of z: ");
        z = sc.nextInt();
        m = maximum(x, y, z);
        System.out.println("\nThe maximum is: " + m);
    } // End of the main method

    static int maximum(int a, int b, int c) {
        int result = 0;
        if (a >= b && a >= c) {
            result = a;
        }
        if (b >= a && b >= c) {
            result = b;
        }
        if (c >= a && c >= b) {
            result = c;
        }
        return result;
    } // End of the maximum method

} // End of the Maximum class


