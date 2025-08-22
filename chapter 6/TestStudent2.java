// prog 6.7: TestStudent2.java
// A program that tests the Student class with private data

public class TestStudent2 {

    public static void main(String args[]) {
        String fullNameSt;
        double avg;

        Student2 e1, e2;

        e1 = new Student2();

        e1.setFirstName("Ali");
        e1.setLastName("Merzaki");
        e1.setGrade1(12);
        e1.setGrade2(14);

        e2 = new Student2();

        e2.setFirstName("Youssef");
        e2.setLastName("Hamdane");
        e2.setGrade1(-6);
        e2.setGrade2(24);

        fullNameSt = e1.getFullName();
        avg = e1.getAverage();
        System.out.println("The average marks of the student  " + fullNameSt
                + "is :" + avg);

        System.out.println(
                " The average marks of the student  " + e2.getFirstName() + " "
                + e2.getLastName()
                + " is :" + (e2.getGrade1() + e2.getGrade2()) / 2);
    }
}// End of the TestStudent2 class

