// prog 10.1: Lambda.java  
// A program that defines the Student class by redefining

import java.util.ArrayList;

public class Lambda {
    public static void main(String[] args) {
        ArrayList<Student4>  students = new ArrayList<>(); 
        students.add(new Student4("Khalid", "Moumen", 45, 75, 50));
        students.add(new Student4("Aisha", "Malaki", 40, 50, 50));
        students.add(new Student4("Oumaima", "Merzaki", 65, 60, 50));
        students.add(new Student4("Hamid", "Tachfine", 85, 80, 50));
        students.add(new Student4("Kaoutar", "Nabolssi", 60, 45, 50));
        System.out.println("/////////// Using imperative approach ///////////");
        System.out.println("//// Get successful students (Avg >= 50)");
        for (Student4 student : students) {
            if (student.getAverage() >= 50) {
                System.out.println(student.toString());
            }
        }
        System.out.println("/////////// Using declarative approach ///////////");
        System.out.println("//// Get successful students (Avg >= 50)");
        students.forEach(student -> System.out.print( student.getAverage() >= 50 ? student.toString()+"\n":""));
    }
}





        
//        ///////////////////////////////////////
//        System.out.println("////////////// using functional approach //////////////");
//        ///////////////////////////////////////
//        System.out.println("//// Get females");
//
//        Arrays.stream(students)
//            .filter(student -> Gender.FEMALE.equals(student.gender))
//            .forEach(System.out::println);
//
//        ///////////////////////////////////////
//        System.out.println("//// Get Avg for all students");
//
//        Double avg = Arrays.stream(students)
//            .map(student -> student.getAverage())
//            .mapToDouble(Double::doubleValue)
//            .average()
//            .getAsDouble();
//        System.out.println(avg);
//        ///////////////////////////////////////
//        System.out.println("//// Get Avg for all females");
//
//        avg = Arrays.stream(students)
//            .filter(student -> Gender.FEMALE.equals(student.gender))
//            .map(student -> student.getAverage())
//            .mapToDouble(Double::doubleValue)
//            .average()
//            .getAsDouble();
//        System.out.println(avg);