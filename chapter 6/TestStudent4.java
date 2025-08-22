// prog 6.10: TestStudent4.java
// A program that tests the Student class with private data

public class TestStudent4 {

    public static void main(String args[]) {
        Student4 e1, e2;

        e1 = new Student4();
        e2 = new Student4("Youssef", "Hamdane", -6, 24);

        System.out.println(
                "The average of the student " + e1.getFullName() + " is :" + e1.getAverage());

        System.out.println(
                " The average of the student " + e2.getFullName() + " is :" + e2.getAverage());
    }
}// End of the TestStudent4 class

