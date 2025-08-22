// prog 8.5: TestStudentAndProfessor.java
// A program that tests
// the Student, Professor and Person classes

package com.book.java.ch8;

public class TestStudentAndProfessor {

    public static void main(String args[]) {
        Person person;
        Student Student;
        Professor Professor;

        person = new Person();
        person.setLastName("Moumen");
        person.setFirstName("Khalid");

        Student = new Student();
        Student.setLastName("Merzaki");
        Student.setFirstName("Ali");
        Student.setGrade1(12);
        Student.setGrade2(14);

        Professor = new Professor() {
        };
        Professor.setLastName("Tachfine");
        Professor.setFirstName("Hamid");
        Professor.setNumberOfHours(10);

        System.out.println("The person is " + person);
        System.out.println("The student is " + Student);
        System.out.println("The professor is " + Professor);
    }
}// End of the TestStudentAndProfessor class

