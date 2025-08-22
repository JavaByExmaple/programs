// prog 8.9: Person3.java
// A program that defines the Person class with constructor

public class Person3 {

    protected String firstName;
    protected String lastName;

    public Person3(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String toString() {
        return "The person is " + firstName + " " + lastName;
    }

} // End of the Person class

