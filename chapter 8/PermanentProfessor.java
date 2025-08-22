// prog 8.16: PermanentProfessor.java
// A program which defines the class PermanentProfessor by redefining
// the computeSalary () method inherited from the Person class

public class PermanentProfessor extends Professor2 {

    private double salary;

    public PermanentProfessor(String firstName, String lastName,
            String course, double salary) {
        super(firstName, lastName, course);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            this.salary = 0;
        } else {
            this.salary = salary;
        }
    }

    public double computeSalary() {
        return salary;
    }
}// End of the PermanentProfessor class

