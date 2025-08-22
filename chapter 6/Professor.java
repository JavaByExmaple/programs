// prog 6.2: Professor.java
// A program that defines the Professor class

public class Professor {

    public String firstName;
    public String lastName;

    public int numberHours;
    public final int HOURLY_RATE = 200;

    public String getName() {
        return firstName + " " + lastName;
    }

    public int getSalary() {
        return HOURLY_RATE * numberHours;
    }

}// End of the Professor class

