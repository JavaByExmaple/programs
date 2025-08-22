// prog 7.4: Student.java
// A program that counts the number of students created
public class Student6 {

    private String firstName;
    private String lastName;
    private double grade;
    private static int counter = 0;

    public static int getCounter() {
        return counter;
    }

    public Student6(String firstName, String lastName, double grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
        System.out.println("Student creation " + firstName + " " + lastName);
        counter++;
    }

}// End of the Student6 class

