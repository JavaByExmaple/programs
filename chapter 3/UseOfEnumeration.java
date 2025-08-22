// prog 3.8: UseOfEnumeration.java
public class UseOfEnumeration {
   
    public enum Computation {
         SQUARE, SQUARE_ROOT, CUBE
    }
     
    public static void main(String args[]) {
        int i;
        int arr[] = {6, 9, -2, 18};
        Computation computation[] = {Computation.SQUARE, Computation.SQUARE_ROOT,
                                     Computation.SQUARE, Computation.CUBE,};
        for (i = 0; i < arr.length; i++) {
            switch (computation[i]) {
                case SQUARE:      arr[i] = (int) Math.pow(arr[i], 2); break;
                case SQUARE_ROOT: arr[i] = (int) Math.pow(arr[i], 0.5); break;
                case CUBE:        arr[i] = (int) Math.pow(arr[i], 3); break;
            }
            System.out.print("arr[" + i + "] = " + arr[i] + "\n");
        }
    }
    
} // End of the class UseOfEnumeration

