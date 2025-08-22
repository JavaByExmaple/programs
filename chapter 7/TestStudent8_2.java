// prog 7.10: TestStudent8_2.java

public class TestStudent8_2 {

    public static void main(String args[]) {
        Student8 s1, s2;

        s1 = new Student8("Youssef", "Hamdane", 12);
        s2 = new Student8("Ali", "Marzaki", 15);

        s1 = null;
        s2 = null;
        System.gc();
    }
}// End of the TestStudent8_2 class


