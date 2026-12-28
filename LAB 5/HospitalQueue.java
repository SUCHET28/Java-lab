import java.util.*;

class Patient {
    String name;
    String type;
    int priority;
    int arrivalOrder;

    public Patient(String name, String type,
                   int priority, int arrivalOrder) {
        this.name = name;
        this.type = type;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }
}

public class HospitalQueue {

    public static void main(String[] args) {

        // Lower priority number means higher priority
        PriorityQueue<Patient> queue =
            new PriorityQueue<>(
                Comparator.comparingInt((Patient p) -> p.priority)
                          .thenComparingInt(p -> p.arrivalOrder)
            );

        int token = 1;

        // Adding patients in arrival order
        queue.add(new Patient("Arun", "Routine", 2, token++));
        queue.add(new Patient("Meena", "Emergency", 1, token++));
        queue.add(new Patient("Rahul", "Routine", 2, token++));
        queue.add(new Patient("Priya", "Emergency", 1, token++));
        queue.add(new Patient("Kiran", "Routine", 2, token++));

        System.out.println("Hospital Token Management");
        System.out.println("\nPatient Serving Order:");

        while (!queue.isEmpty()) {

            Patient p = queue.poll();

            System.out.println(
                "Patient: " + p.name +
                " | Type: " + p.type +
                " | Arrival: " + p.arrivalOrder
            );
        }
    }
}