
// prog 8.11: Person4.java
// A program that defines the abstract class Person
public abstract class Person4 {

    protected String firstName;
    protected String lastName;

    public Person4(String firstName, String lastName) {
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
        return "\nFirst Name: " + firstName + " – Last Name : " + lastName;
    }

    public abstract double computeSalary();
}// End of the Person4 class
