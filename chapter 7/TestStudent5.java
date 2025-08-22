// prog 7.3: TestStudent5.java 
// A program that tests the Student class with composition with the Date class .  

public class TestStudent5 {

    public static void main(String args[]) {
        Student5 student;
        Date date;

        date = new Date(5, 11, 2004);
        student = new Student5("Hamdane", "Youssef", 12, 14, date);
        System.out.println("The student is " + student);
    }
}// End of the TestStudent5 class

