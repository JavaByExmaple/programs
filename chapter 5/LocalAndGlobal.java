// prog 5.4: LocalAndGlobal.java
// A program that uses local and global variables

public class LocalAndGlobal {

    static int a = 0;
    static int x = 1;

    public static void main(String args[]) {
        int b, x = 12;
        System.out.println("\nThe value of a in main is: " + a);
        System.out.println("\nThe value of x in main is: " + x);
        local();
        global();
        local();
        global();
        System.out.println("The value of x in start is: " + x);
    } // End of the start method

    static void local() {
        int c, x = 100;
        System.out.println("\nThe value of a in start is: " + a);
        System.out.println("The value of x in start is : " + x);
        x = x + 5;
        System.out.println("The value of x in start is : " + x);
        return;
    } // End of the local method

    static void global() {
        int d;
        System.out.println("\nThe value of a in start is : " + a);
        System.out.println("The value of x in start is : " + x);
        x = x + 1;
        System.out.println("The value of x in start is : " + x);
        return;
    } // End of the global method

} // End of the LocalEtGlobal method


