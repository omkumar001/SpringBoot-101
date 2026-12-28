// Bad Design
/*
class NotificationService {
    public void sendNotification(String notificationType, String message) {
        if (notificationType.equals("EMAIL")) {
            System.out.println("Sending email: " + message);
        }
        else if (notificationType.equals("SMS")) {
            System.out.println("Sending SMS: " + message);
        }
        else if (notificationType.equals("PUSH")) {
            System.out.println("Sending push: " + message);
        }
    }
}
*/

// Good Design
interface Notificationnn {
    void send(String message);
}

class EmailNotificationn implements Notificationnn {
    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotificationn implements Notificationnn {
    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotificationn implements Notificationnn {
    @Override
    public void send(String message) {
        System.out.println("Push: " + message);
    }
}

class NotificationServiceeee {
    private final Notificationnn notification;

    NotificationServiceeee(Notificationnn notification) {
        this.notification = notification;
    }
    public void sendNotification(String message) {
        notification.send(message);
    }
}

public class NotificationDelivery {
    public static void main(String[] args) {
        NotificationServiceeee notificationService = new NotificationServiceeee(new EmailNotificationn()); 
        // We have used constructor injection over here, This means the caller still decides which implementation is used.
        // If the application needs to dynamically select notification providers based on user preferences, we need an additional selection mechanism.
        // A factory or a dependency-injection configuration can resolve the appropriate implementation.
        notificationService.sendNotification("Hello via Email!");
    }
}
