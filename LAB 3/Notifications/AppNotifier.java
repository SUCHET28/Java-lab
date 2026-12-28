package Notifications;

public class AppNotifier implements Notifier {

    @Override
    public void sendNotification(String message) {
        System.out.println("App Notification: " + message);
    }
}