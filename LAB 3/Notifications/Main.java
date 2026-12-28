package Notifications;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Notification System");
        System.out.println("1. Email");
        System.out.println("2. SMS");
        System.out.println("3. App");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter notification message: ");
        String message = sc.nextLine();

        Notifier notifier;

        switch (choice) {
            case 1:
                notifier = new EmailNotifier();
                break;

            case 2:
                notifier = new SMSNotifier();
                break;

            case 3:
                notifier = new AppNotifier();
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        notifier.sendNotification(message);

        sc.close();
    }
}