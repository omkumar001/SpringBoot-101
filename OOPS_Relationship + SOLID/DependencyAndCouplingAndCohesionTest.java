interface PaymentMethod1 {
    public void pay(int amount);
}

class UpiPayment1 implements PaymentMethod1 {
    @Override
    public void pay(int amount){
        System.out.println("Processing payment of " + amount + " via UPI");
    }
}

class CardPayment1 implements PaymentMethod1{
    @Override
    public void pay(int amount){
        System.out.println("Processing payment of " + amount + " via Card");
    }
}

class PaymentService1 {
    private final PaymentMethod1 method;

    PaymentService1(PaymentMethod1 paymentMethod){
        this.method = paymentMethod;
    }

    public void processPayment(int amount){
        method.pay(amount);
    }
}

interface Notification {
    public void notify(String message);
}

class EmailService implements Notification{
    @Override
    public void notify(String message){
        System.out.println("Sending email : "+message);
    }
}

class SmsService implements Notification{
    @Override
    public void notify(String message){
        System.out.println("Sending SMS :"+message);
    }
}

class MessagingService {
    private final Notification notification;
    MessagingService(Notification notification){
        this.notification = notification;
    }

    public void processMessage(String message){
        notification.notify(message);
    }
}

class OrderService {
    private final MessagingService messagingService;
    private final PaymentService1 paymentService;

    OrderService(PaymentService1 paymentService, MessagingService messagingService){
        this.messagingService = messagingService;
        this.paymentService = paymentService;
    }

    public void processPay(int amount){
        paymentService.processPayment(amount);
    }

    public void notifyUsers(String message){
        messagingService.processMessage(message);
    }
}

public class DependencyAndCouplingAndCohesionTest {
    public static void main(String[] args) {
        OrderService order = new OrderService(new PaymentService1(new UpiPayment1()), new MessagingService(new EmailService()));
        order.processPay(1000);
        order.notifyUsers("Booking confirmed");
    }
}
