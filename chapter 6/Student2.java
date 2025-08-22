// prog 6.6: Student2.java 
// A program that defines the Student2 class 
// by restricting access to data 
public class Student2 {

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

    public void setFirstName(String p) {
        firstName = p;
    }

    public void setLastName(String n) {
        lastName = n;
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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

} // End of the Student2 class 


