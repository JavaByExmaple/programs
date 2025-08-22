// prog 8.15: Professor2.java
// A program that defines the Professor class
// by inheriting from the Person class

public abstract class Professor2 extends Person4 {

    protected String course;

    public Professor2(String firstName, String lastName, String course) {
        super(firstName, lastName);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String toString() {
        return super.toString()
                + "\n He teaches the course: " + course;
    }
}// End of the Professor class
