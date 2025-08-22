// prog 7.9: Student8.java
// A program that counts the number of created students 

public class Student8 {

    private String firstName;
    private String lastName;
    private double grade;
    private static int counter = 0;

    public Student8(String firstName, String lastName, double grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
        System.out.println("Student creation " + firstName + " " + lastName);
        counter++;
    }

    public void finalize() {
        System.out.println("Student deletion " + firstName + " " + lastName);
        counter--;
        System.out.println("The students number is: " + counter);
    }

    public static int getCounter() {
        return counter;
    }

}// End of the Student8 class

