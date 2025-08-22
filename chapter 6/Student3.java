// prog 6.8: Student3.java
// A program that defines the Student3 class
// by restricting access to data

public class Student3 {

    private String firstName;
    private String lastName;
    private double grade1;
    private double grade2;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGrade1() {
        return grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

}// End of the Student class

