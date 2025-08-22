// prog 8.6: Person.java
// A program that defines the Person class

public class Person2 {

    protected String firstName;
    protected String lastName;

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
        return lastName + " " + firstName;
    }

}// End of the Person class

