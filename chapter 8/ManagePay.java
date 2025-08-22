// prog 8.18: ManagePay.java
// A program which defines the ManagePay class which allows
// compute and display the payroll for all the people
public class ManagePay {

    public static void main(String args[]) {
        int j;
        Student4 aStudent = new Student4("Karim", "Merzaki", 17, 16, 25);
        Employee anEmployee = new Employee("Hamid", "Mouline", 4500, "head of professors");
        PermanentProfessor aPerProf = new PermanentProfessor("Majid", "Madihi", "Markting", 5000);
        AdjunctProfessor adjProf = new AdjunctProfessor("Mohamed", "Fermachi", "Algorithmic", 50);

        Person4 theSalaries[] = new Person4[4];
        theSalaries[0] = aStudent;
        theSalaries[1] = anEmployee;
        theSalaries[2] = aPerProf;
        theSalaries[3] = adjProf;

        for (int i = 0; i <= theSalaries.length - 1; i++) {
            j = i + 1;
            System.out.print("\n\n the employee num " + j + " is a "
                    + theSalaries[i].getClass().getName());
            System.out.print(theSalaries[i]);
            System.out.print("\nHis salary is: " + theSalaries[i].computeSalary() + " DH");
        }

    } // End of the main
} // End of the ManagePay class
