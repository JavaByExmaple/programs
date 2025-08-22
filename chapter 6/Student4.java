// prog 6.9: Student4.java
// A program that defines the student class
// by restricting access to data and
// by overloading the constructor

public class Student4 {

    private String firstName;
    private String lastName;
    private double grade1;
    private double grade2;

    public Student4() {
        setStudent("Mohamed", "Mohamed", 10, 10);
    }

    public Student4(String firstName, String lastName, double grade1, double grade2) {
        setStudent(firstName, lastName, grade1, grade2);
    }

    public void setStudent(String firstName, String lastName, double grade1, double grade2) {

        setFirstName(firstName);
        setLastName(lastName);
        setGrade1(grade1);
        setGrade2(grade2);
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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

}// End of the Student4 class

