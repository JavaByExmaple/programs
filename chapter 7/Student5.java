package com.book.java.ch5;

// prog 5.10: Student5.java 
// A program that defines the student class 
// by restricting access to data and 
// by overloading the constructor and composing it with the Date class 
public class Student5 {

    private String firstName;
    private String lastName;
    private double grade1;
    private double grade2;
    private Date dateOfBirth;

    public Student5(String firstName, String lastName,
            double grade1, double grade2, Date dateOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.dateOfBirth = dateOfBirth;
    }

    public String toString() {
        return firstName + " " + lastName + ","
                + (grade1 + grade2) / 2 + "," + dateOfBirth;
    }

}// End of Student class 

