
// prog 8.12: Student4.java  
// A program that defines the Student class by redefining
// the computeSalary() method inherited from the Person class
public class Student4 extends Person4 {

    private double grade1;
    private double grade2;
    private static final double HOURLY_RATE = 50;
    private double numberHours;

    public Student4(String firstName, String lastName,
            int grade1, int grade2, int numberHours) {
        super(firstName, lastName);
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.numberHours = numberHours;
    }

    public double getGrade1() {
        return grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public double getNumberHours() {
        return numberHours;
    }

    public void setGrade1(double grade1) {
        if (grade1 < 0 || grade1 > 20) {
            this.grade1 = 0;
        } else {
            this.grade1 = grade1;
        }
    }

    public void setGrade2(double grade1) {
        if (grade2 < 0 || grade2 > 20) {
            this.grade2 = 0;
        } else {
            this.grade2 = grade2;
        }
    }

    public void setNumberHours(double numberHours) {
        if (numberHours < 0) {
            this.numberHours = 0;
        } else {
            this.numberHours = numberHours;
        }
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\n has the grades: " + grade1 + " and " + grade2;
    }

    public double computeSalary() {
        return numberHours * HOURLY_RATE;
    }
}// End of the Student4 class
