interface Payable {
    void pay();
}

interface Refundable {
    void refund();
}

class Payment implements Payable, Refundable {
    public void pay(){
        System.out.println("Payment done");
    }
    public void refund(){
        System.out.println("Refund done");
    }
}

interface NotificationSender1 {
    void sendNotification();
    default void logNotification(){
        System.out.println("Notification logged");
    }
}

interface  EmailNotificationSender extends NotificationSender1 {
    void sendEmail();
}

class EmailNotification1 implements EmailNotificationSender {
    @Override 
    public void sendEmail() {
        System.out.println("Email sent");
    }
    @Override 
    public void sendNotification() {
        System.out.println("Email notification sent");
    }
    @Override 
    public void logNotification() {
        EmailNotificationSender.super.logNotification();
        System.out.println("Email notification logged");
    }
}

interface A {
    default void execute() {
        System.out.println("Executing A");
    }
}

interface B {
    default void execute() {
        System.out.println("Executing B");
    }
}

 class C implements A,B {
    @Override
    public void execute() {
        A.super.execute();
        B.super.execute();
        System.out.println("Executing C");
    }
}

public class InterfaceDeepDiveTest {
    public static void main(String[] args) {
        Payment payment = new Payment();
        payment.pay();
        payment.refund();
        EmailNotification1 emailNotification = new EmailNotification1();
        emailNotification.sendEmail();
        emailNotification.sendNotification();
        emailNotification.logNotification();
        C c = new C();
        c.execute();
    }
}
