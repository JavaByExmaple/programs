// prog 3.1: RoundOffTest.java
// A Java program to show the use of Round Off errors 

public class RoundOffTest {

    public static void main(String[] args) {
        double a = 2.99;
        double b = 4.00;

        //Without rounding off errors
        System.out.println("a = " + (a / 2.0));
        //Rounding off errors
        System.out.println("a = " + (Math.round(a) / 2.0));

    } // End of the main method
} // End of the RoundOffTest class

