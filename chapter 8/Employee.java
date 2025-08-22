// prog 6.14: Employee.java
// A program that defines the Employee class by redefining
// the computeSalary() method inherited from the Person class

public class Employee extends Person4 {

    private double salary;
    private String position;

    public Employee(String firstName, String lastName, double salary,
            String position) {
        super(firstName, lastName);
        this.salary = salary;
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalaire(double salaire) {
        if (salary < 0) {
            this.salary = 0;
        } else {
            this.salary = salary;
        }
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String toString() {
        return super.toString()
                + "\n Is at the position of: " + position;
    }

    public double computeSalary() {
        return salary;
    }
}// End of the Employee class

