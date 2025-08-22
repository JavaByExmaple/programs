// prog 8.17: AdjunctProfessor.java
// A program which defines the Professor Vacataire class by redefining
// the computeSalary() method inherited from the Person class
public class AdjunctProfessor extends Professor2 {

    private static final double HOURLY_RATE = 300;
    private double numberHours;

    public AdjunctProfessor(String firstName, String lastName,
            String course, int numberHours) {
        super(firstName, lastName, course);
        this.numberHours = numberHours;
    }

    public double getNumberHours() {
        return numberHours;
    }

    public void setNumberHours(double numberHours) {
        if (numberHours < 0) {
            this.numberHours = 0;
        } else {
            this.numberHours = numberHours;
        }
    }

    public double computeSalary() {
        return numberHours * HOURLY_RATE;
    }
}// End of the AdjunctProfessor class

