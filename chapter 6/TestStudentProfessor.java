// prog 6.3: TestStudentProfessor.java
// A program that tests
// Student and Professor classes

public class TestStudentProfessor {

    public static void main(String args[]) {
        String fullNameSt, fullNamePr;
        int sal;
        double avg;

        Student e1;
        Professor p1;

        e1 = new Student();

        e1.firstName = "Ali";
        e1.lastName = "Merzaki";
        e1.grade1 = 12;
        e1.grade2 = 14;

        p1 = new Professor();

        p1.firstName = "Hamid";
        p1.lastName = "Tachfine";
        p1.numberHours = 10;

        fullNameSt = e1.getName();
        avg = e1.getAverage();
        System.out.println("The average of the student " + fullNameSt + " is:" + avg);

        fullNamePr = p1.getName();
        sal = p1.getSalary();
        System.out.println("The salary of the professor " + fullNamePr + " is:" + sal);
    }
}// End of the TestStudentProfessor class
