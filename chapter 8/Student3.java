// prog 8.10: Student3.java 
// A program that defines the Student2 class 
// by restricting access to data 

public class Student3 extends Person3 {

    private double grade1;
    private double grade2;

    public double getGrade1() {
        return grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public void setGrade1(double n1) {
        if (n1 < 0 || n1 > 20) {
            grade1 = 0;
        } else {
            grade1 = n1;
        }
    }

    public void setGrade2(double n2) {
        if (n2 < 0 || n2 > 20) {
            grade2 = 0;
        } else {
            grade2 = n2;
        }
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

    public String toString() {
        return "The student" + firstName + " " + lastName + "has the grades: "
                + grade1 + " and " + grade2;
    }

} // End of the Student2 class 

