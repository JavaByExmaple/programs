// prog 8.11: Student3_Test.java
// A program that tests  
// Student, Person classes with the use of constructors

public class Student3Test {

    public static void main(String args[]) {
        Person3 person;
        Student3 student;

        person = new Person3("Moumen", "Khalid");
        student = new Student3("Merzaki", "Ali", 12, 14);

        System.out.println(person);
        System.out.println(student);
    }
}// End of the StudentTest4 class
