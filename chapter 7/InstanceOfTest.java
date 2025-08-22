    // prog 6.4: InstanceOfTest.java
    // A program that shows how instanceof works with an interface.

    public class InstanceOfTest {

        public static void main(String args[]) {
            Student student = new Student();
            if (student instanceof Student) {
                System.out.println("student is an instanceof Student");
            }
            if (student instanceof Person) {
                System.out.println("student is an instanceof Person");
            }
            if (student instanceof Resources) {
                System.out.println("student is an instanceof Resources");
            }
            if (student instanceof Professor) {
                System.out.println("student is an instanceof Professor");
            }
        }
    }// End of the InstanceOfTest class


