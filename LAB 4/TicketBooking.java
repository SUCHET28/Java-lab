import java.util.Scanner;

// Custom exception for unavailable seats
class SeatsUnavailableException extends Exception {
    public SeatsUnavailableException(String message) {
        super(message);
    }
}

// Custom exception for invalid passenger details
class InvalidPassengerException extends Exception {
    public InvalidPassengerException(String message) {
        super(message);
    }
}

public class TicketBooking {

    private static int availableSeats = 2;

    public static void bookTicket(String name, int age)
            throws SeatsUnavailableException,
                   InvalidPassengerException {

        // Validate passenger details first
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidPassengerException(
                "Passenger name cannot be empty!"
            );
        }

        if (age <= 0 || age > 120) {
            throw new InvalidPassengerException(
                "Invalid passenger age!"
            );
        }

        // Check seat availability
        if (availableSeats <= 0) {
            throw new SeatsUnavailableException(
                "No seats available!"
            );
        }

        // Update seat count only after all validations pass
        availableSeats--;

        System.out.println("Booking successful!");
        System.out.println("Passenger: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ticket Booking System");
        System.out.println("Available seats: " + availableSeats);

        for (int i = 1; i <= 3; i++) {

            System.out.println("\nBooking " + i);

            System.out.print("Enter passenger name: ");
            String name = sc.nextLine();

            System.out.print("Enter passenger age: ");
            int age = sc.nextInt();
            sc.nextLine();

            try {
                bookTicket(name, age);

            } catch (InvalidPassengerException |
                     SeatsUnavailableException e) {

                System.out.println("Booking failed: " + e.getMessage());
            }

            System.out.println(
                "Remaining seats: " + availableSeats
            );
        }

        sc.close();
    }
}