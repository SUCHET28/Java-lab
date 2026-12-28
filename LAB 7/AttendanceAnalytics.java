import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String className;
    double attendance;

    Student(String name, String className, double attendance) {
        this.name = name;
        this.className = className;
        this.attendance = attendance;
    }
}

public class AttendanceAnalytics {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student("Arun", "CSE-A", 85),
            new Student("Meena", "CSE-A", 70),
            new Student("Rahul", "CSE-A", 60),
            new Student("Priya", "CSE-B", 92),
            new Student("Kiran", "CSE-B", 75),
            new Student("Sneha", "CSE-B", 65)
        );

        double requirement = 75.0;

        // Display students below attendance requirement
        System.out.println("Students Below Attendance Requirement:");

        students.stream()
            .filter(s -> s.attendance < requirement)
            .forEach(s -> System.out.printf(
                "%s | %s | %.1f%%%n",
                s.name, s.className, s.attendance
            ));

        // Calculate class-wise average attendance
        Map<String, Double> classAverage = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.className,
                TreeMap::new,
                Collectors.averagingDouble(s -> s.attendance)
            ));

        System.out.println("\nClass-wise Average Attendance:");

        classAverage.forEach((className, average) ->
            System.out.printf("%s : %.2f%%%n", className, average)
        );

    }
}