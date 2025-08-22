public class SupervisionTest {

    public static void main(String args[]) {

        Student theStudent = new Student("Ali", "Merzaki", 12, 14);
        Professor theProfessor = new Professor("Hamid", "Tachfine", 10);
        Supervision<Student> theSupervision = new Supervision<>(theProfessor, theStudent, "master supervision");
        System.out.println("The supervision intitled: " + theSupervision.getSubject());
        System.out.println("Is directed by: " + theSupervision.getSupervisor().getName());
        System.out.println("For the benefit of: " + theSupervision.getSupervisee().getFullName());
    }
}
