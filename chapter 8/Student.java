// prog 8.2: Student.java
// A program that define the Student class
// by inheriting the Person class

public class Student extends Person {

    private double grade1;
    private double grade2;

    public double getGrade1() {
        return grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public void setGrade1(double grade1) {
        if (grade1 < 0 || grade1 > 20) {
            this.grade1 = 0;
        } else {
            this.grade1 = grade1;
        }
    }

    public void setGrade2(double grade2) {
        if (grade2 < 0 || grade2 > 20) {
            this.grade2 = 0;
        } else {
            this.grade2 = grade2;
        }
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

    public String toString() {
        return super.toString() + " " + grade1 + " " + grade2;
    }

}// End of the Student class
