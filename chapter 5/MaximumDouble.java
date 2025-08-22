// prog 5.3: MaximumDouble.java
// A program calling the maximum method

public class MaximumDouble {

    public static void main(String args[]) {
        int[] array = {1, 5, 4};
        int a = 1, b = 5, c = 4;
        int m = maximumDouble(array);
        System.out.println("\nThe maximumDouble of " + array[0] + ", "
                + array[1] + ", " + array[2] + " is: " + m);
        m = maximumDouble(a, b, c);
        System.out.println("\nThe maximumDouble of " + a + ", " + b + ", " + c
                + " is: " + m);
    } // End of the main method

    static int maximumDouble(int a[]) {
        int max = 0;
        a[0] *= 2;
        a[1] *= 2;
        a[2] *= 2;
        if (a[0] > max) {
            max = a[0];
        }
        if (a[1] > max) {
            max = a[1];
        }
        if (a[2] > max) {
            max = a[2];
        }
        return max;
    } // End of the maximumDouble method

    static int maximumDouble(int aa, int bb, int cc) {
        int max = 0;
        aa *= 2;
        bb *= 2;
        cc *= 2;
        if (aa > max) {
            max = aa;
        }
        if (bb > max) {
            max = bb;
        }
        if (cc > max) {
            max = cc;
        }
        return max;
    } // End of the maximumDouble method

} // End of the maximumDouble class

