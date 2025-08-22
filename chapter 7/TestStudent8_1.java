// prog 7.8: TestStudent8_1.java
// A program that counts the number of created students 
public class TestStudent8_1 {

    public static void main(String args[]) {
        Student8 s1, s2;

        s1 = new Student8("Youssef", "Hamdane", 12);
        s2 = new Student8("Ali", "Marzaki", 15);

        s1 = null;
        System.gc();
    }
}// End of the TestStudent8_2 class

