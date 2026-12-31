interface PaymenttMethod {
    void pay(double amount);
}

class CreditCardPayment implements PaymenttMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class UPIPayment implements PaymenttMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

class PaypalPayment implements PaymenttMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}

class NetBankingPayment implements PaymenttMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Net Banking.");
    }
}

class PaymenttService {
    private final PaymenttMethod paymentMethod;

    public PaymenttService(PaymenttMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    public void processPayment(double amount) {
        paymentMethod.pay(amount);
    }
}

public class OcpExerciseA {
    public static void main(String[] args) {
        // Choice can be based on the selecting the payment method per transaction in that case the payment method should also be supplied to the processPayment method.
        // But if the payment method is fixed for a transaction then it can be supplied to the constructor of the PaymentService class. 
        // It totally depends on the requirement of the application. If the payment method is fixed for a transaction, then it can be supplied to the constructor of the PaymentService class.
        PaymenttService paymentService = new PaymenttService(new CreditCardPayment());
        paymentService.processPayment(100.0);

        paymentService = new PaymenttService(new UPIPayment());
        paymentService.processPayment(200.0);

        paymentService = new PaymenttService(new PaypalPayment());
        paymentService.processPayment(300.0);

        paymentService = new PaymenttService(new NetBankingPayment());
        paymentService.processPayment(400.0);
    }
}
