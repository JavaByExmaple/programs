// prog 7.7: TestStudent7.java
// A program that tests the Student class with counter

public class TestStudent7 {

    public static void main(String args[]) {
        Student7 s1, s2;

        System.out.println("The number of students created is" + Student7.getCounter());

        s1 = new Student7("Youssef", "Hamdane", 12);
        System.out.println("The number of students created is" + s1.getCounter());

        s2 = new Student7("Ali", "Marzaki", 15);
        System.out.println("The number of students created is" + s2.getCounter());
    }
}// End of the class StudentTest6 

