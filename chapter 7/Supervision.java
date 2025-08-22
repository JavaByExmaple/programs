// prog 7.14: Supervision.java
// Program of the generic class Supervision

public class Supervision<T> {

    private Professor supervisor;
    private T supervisee;
    private String subject;

    public Supervision(Professor supervisor, T supervisee, String subject) {
        this.supervisor = supervisor;
        this.supervisee = supervisee;
        this.subject = subject;
    }

    public Professor getSupervisor() {
        return supervisor;
    }

    public T getSupervisee() {
        return supervisee;
    }

    public String getSubject() {
        return subject;
    }

    public void setSupervisor(Professor newValue) {
        supervisor = newValue;
    }

    public void setSupervisee(T newValue) {
        supervisee = newValue;
    }

    public void setSubject(String newValue) {
        subject = newValue;
    }
}

