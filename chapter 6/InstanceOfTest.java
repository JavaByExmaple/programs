// prog 6.4: InstanceOfTest.java
// A program that shows how instanceof works with an interface.
public class InstanceOfTest {

    public static void main(String args[]) {
        Student st = new Student();
        Professor pr = new Professor();
        // basic "instanceof class" test:     
        // the Student reference is clearly an instance of the Student class,

        if (st instanceof Student) {
            System.out.println("st is an instanceof Student");
        } else {
            System.out.println("st is not an instanceof Student");
        }
         // basic "instanceof class" test:     
        // the Professor reference is clearly an instance of the Professor class,
        if (pr instanceof Professor) {
            System.out.println("pr is an instanceof Professor");
        } else {
            System.out.println("pr is not an instanceof Professor");
        }
    }

}// End of the InstanceOfTest class

