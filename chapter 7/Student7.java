// prog 7.6: Student7.java 
// A program that counts the number of the created students
public class Student7 {

    private String firstName;
    private String lastName;
    private double grade;
    private static int counter = 0;

    public Student7(String firstName, String lastName, double grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
        System.out.println("Student creation " + firstName + " " + lastName);
        counter++;
    }

    public static int getCounter() {
        return counter;
    }

}// Fin de la classe Student 

