
package com.book.java.ch5;

public class TestStudentProfessor2 {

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
    }  //End of class Student

    public class Professor {

        public String firstName;
        public String lastName;
        public int numberHours;
        public final int HOURLY_RATE = 200;

        public String getName() {
            return firstName + " " + lastName;
        }

        public int getSalary() {
            return HOURLY_RATE * numberHours;
        }
    } //End of class Professor

     void main(String args[]) {
        String fullNameSt, fullNamePr;
        int sal;
        double avg;
       Student s1;
        Professor p1;

        s1 = new Student();
        s1.firstName = "Ali";
        s1.lastName = "Merzaki";
        s1.grade1 = 12;
        s1.grade2 = 14;

        p1 = new Professor();
        p1.firstName = "Hamid";
        p1.lastName = "Tachfine";
        p1.numberHours = 10;

        fullNameSt = s1.getName();
        avg = s1.getAverage();
        System.out.println("The average of the student" + fullNameSt + " is:" + avg);
        fullNamePr = p1.getName();
        sal = p1.getSalary();
        System.out.println("The salary of the professor "
                + fullNamePr + " is:" + sal);
    }

}
