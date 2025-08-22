// prog 8.8: TestStudent2.java
// A program that tests the Student class with ptotected data
public class Student2Test {

    public static void main(String args[]) {

        Student2 student;

        student = new Student2();

        student.setFirstName("Ali");
        student.setLastName("Merzaki");
        student.setGrade1(12);
        student.setGrade2(14);

        System.out.println(student);
    }
} // End of the Student2Test class 
