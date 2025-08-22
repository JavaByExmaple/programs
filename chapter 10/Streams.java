
import java.util.*;

public class Streams {

    public static void main(String[] args) {
        ArrayList<Student4> students = new ArrayList<>();
        students.add(new Student4("Khalid", "Moumen", 12, 15, 50));
        students.add(new Student4("Aisha", "Malaki", 10, 10, 50));
        students.add(new Student4("Oumaima", "Merzaki", 13, 12, 50));
        students.add(new Student4("Hamid", "Tachfine", 17, 16, 50));
        students.add(new Student4("Kaoutar", "Nabolssi", 12, 10, 50));

        System.out.println("/////////// Using imperative approach ///////////");
        System.out.println("//// Get successful students ( >= 12)");

        for (Student4 student : students) {
            if (student.getAverage() >= 12) {
                System.out.println(student.toString());
            }
        }

        System.out.println("/////////// Using declarative approach //////////");
        System.out.println("//// Get successful students ( >= 12)");
        students.stream()
                .filter(student -> student.getAverage() >= 12)
                .forEach(System.out::println);

        ///////////////////////////////////////
        System.out.println("//// Get Avg for all students");

        Double avg = students.stream()
                .map(student -> student.getAverage())
                .mapToDouble(Double::doubleValue)
                .average()
                .getAsDouble();
        System.out.println(avg);
        ///////////////////////////////////////
        System.out.println("//// Get Avg for successful students");

        OptionalDouble avg1 = students.stream()
                .filter(student -> student.getAverage() >= 12)
                .map(student -> student.getAverage())
                .mapToDouble(Double::doubleValue)
                .average();
        if (avg1.isPresent()) {
            System.out.println(avg1.getAsDouble());
        }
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
