// prog 7.5: TestStudent6.java 
// A program that tests the Student6 class.  

public class TestStudent6 {

    public static void main(String args[]) {
        Student6 s1, s2;

        System.out.println("The number of students created is" + Student6.getCounter());

        s1 = new Student6("Hamdane", "Youssef", 12);
        System.out.println("The number of students created is" + s1.getCounter());

        s2 = new Student6("Marzaki", "Ali", 15);
        System.out.println("The number of students created is" + s2.getCounter());
    }
} // End of the TestStudent6 clas