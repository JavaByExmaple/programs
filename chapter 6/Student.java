// prog 6.1: Student.java
// A program that defines the Student class

public class Student {

    public String firstName;
    public String lastName;
    public double grade1;
    public double grade2;

    public String getName() {
        return firstName + " " + lastName;
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

}// End of the Student class

