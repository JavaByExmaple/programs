// prog 5.6: Maximum3.java
// The maximum method overloaded

import java.util.Scanner;

public class Maximum3 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int x, y, z, maxInt;
        double a, b, c, maxDouble;

        System.out.println("\n Give the value of x : ");
        x = sc.nextInt();
        System.out.println("\n Give the value of de y : ");
        y = sc.nextInt();
        System.out.println("\n Give the value of z : ");
        z = sc.nextInt();
        maxInt = maximum(x, y, z);
        System.out.println("\n The maximum is : " + maxInt);

        System.out.println("\n Give the value of a : ");
        a = sc.nextDouble();
        System.out.println("\n Give the value of b : ");
        b = sc.nextDouble();
        System.out.println("\n Give the value of c : ");
        c = sc.nextDouble();
        maxDouble = maximum(a, b, c);
        System.out.println("\n The maximum is : " + maxDouble);

    } // End of the main method

    static int maximum(int a, int b, int c) {
        return Math.max(Math.max(a, b), c);
    } // End of the maximum method for integers

    static double maximum(double a, double b, double c) {
        return Math.max(Math.max(a, b), c);
    } // End of the maximum method for doubles

} // End of class Maximum3


