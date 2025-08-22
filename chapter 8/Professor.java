// prog 8.3: Professor.java
// A program that defines the Professor class
// by inheriting from the class Person

public class Professor extends Person {

    private int numberOfHours;
    public final int HOURLY_RATE = 200;

    public int getNumberOfHours() {
        return numberOfHours;
    }

    public void setNumberOfHours(int numberOfHours) {
        if (numberOfHours < 0)
            this.numberOfHours = 0;
        else this.numberOfHours = numberOfHours;
    }

    public int getSalary() {
        return HOURLY_RATE * numberOfHours;
    }

    public String toString() {
        return super.toString() + " " + numberOfHours;
    }

}// End of the Professor class

