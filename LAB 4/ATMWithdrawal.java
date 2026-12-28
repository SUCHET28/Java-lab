import java.util.Scanner;

// Custom exception for invalid PIN
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}

// Custom exception for insufficient balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class ATMWithdrawal {

    private static final int CORRECT_PIN = 1234;
    private static double balance = 10000.0;

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Allow maximum 3 PIN attempts
            boolean authenticated = false;

            for (int i = 1; i <= 3; i++) {

                try {
                    System.out.print("Enter ATM PIN: ");
                    int pin = sc.nextInt();

                    if (pin != CORRECT_PIN) {
                        throw new InvalidPinException("Incorrect PIN!");
                    }

                    authenticated = true;
                    break;

                } catch (InvalidPinException e) {
                    System.out.println(e.getMessage());
                    System.out.println("Attempts remaining: " + (3 - i));
                }
            }

            if (!authenticated) {
                System.out.println("Account blocked temporarily.");
                return;
            }

            System.out.println("Login successful!");
            System.out.println("Available balance: Rs." + balance);

            try {
                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();

                // Built-in exception for invalid amount
                if (amount <= 0 || amount % 100 != 0) {
                    throw new IllegalArgumentException(
                        "Amount must be positive and a multiple of 100."
                    );
                }

                if (amount > balance) {
                    throw new InsufficientBalanceException(
                        "Insufficient account balance!"
                    );
                }

                balance = balance - amount;

                System.out.println("Withdrawal successful!");
                System.out.println("Withdrawn amount: Rs." + amount);
                System.out.println("Remaining balance: Rs." + balance);

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid amount: " + e.getMessage());

            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}