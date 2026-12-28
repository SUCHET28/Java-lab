import java.util.Scanner;

@FunctionalInterface
interface DiscountPolicy {
    double applyDiscount(double amount);
}

public class DiscountPolicyEngine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lambda expressions define different discount policies
        DiscountPolicy studentDiscount =
                amount -> amount * 0.90;       // 10% discount

        DiscountPolicy festivalDiscount =
                amount -> amount * 0.85;       // 15% discount

        DiscountPolicy bulkDiscount =
                amount -> amount >= 5000
                        ? amount * 0.80
                        : amount;             // 20% if eligible

        System.out.print("Enter order amount: Rs. ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid order amount.");
            sc.close();
            return;
        }

        System.out.println("\nSelect Discount Policy:");
        System.out.println("1. Student Discount (10%)");
        System.out.println("2. Festival Discount (15%)");
        System.out.println("3. Bulk Purchase Discount (20% for orders >= Rs. 5000)");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        DiscountPolicy selectedPolicy;

        switch (choice) {
            case 1:
                selectedPolicy = studentDiscount;
                break;

            case 2:
                selectedPolicy = festivalDiscount;
                break;

            case 3:
                selectedPolicy = bulkDiscount;
                break;

            default:
                System.out.println("Invalid policy selection.");
                sc.close();
                return;
        }

        double finalAmount = selectedPolicy.applyDiscount(amount);
        double savings = amount - finalAmount;

        System.out.println("\n----- Order Summary -----");
        System.out.printf("Original Amount: Rs. %.2f%n", amount);
        System.out.printf("Discount: Rs. %.2f%n", savings);
        System.out.printf("Final Amount: Rs. %.2f%n", finalAmount);

        sc.close();
    }
}