// Bad Design
/*
class PaymentServiceee {
    public void processPayment(String paymentType, double amount) {
        if (paymentType.equals("UPI")) {
            System.out.println("Processing UPI: " + amount);
        }
        else if (paymentType.equals("CREDIT_CARD")) {
            System.out.println("Processing Credit Card: " + amount);
        }
        else if (paymentType.equals("PAYPAL")) {
            System.out.println("Processing PayPal: " + amount);
        }
    }
}
*/

//Good Design
interface PaymentMethoddd {
    void pay(double amount);
}

class UpiPaymenttt implements PaymentMethoddd {
    @Override
    public void pay(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CreditCardPaymenttt implements PaymentMethoddd {
    @Override
    public void pay(double amount) {
        System.out.println("Credit Card payment: " + amount);
    }
}

class PayPalPaymenttt implements PaymentMethoddd {
    @Override
    public void pay(double amount) {
        System.out.println("PayPal payment: " + amount);
    }
}

class ApplePayPaymenttt implements PaymentMethoddd {
    @Override
    public void pay(double amount) {
        System.out.println("Apple Pay payment: " + amount);
    }
}

class PaymentServiceee {
    private final PaymentMethoddd paymentMethod;
    PaymentServiceee(PaymentMethoddd paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        paymentMethod.pay(amount);
    }
}

public class PaymentProcessing {
    public static void main(String[] args) {
        PaymentServiceee paymentService = new PaymentServiceee(new CreditCardPaymenttt());
        paymentService.processPayment(100.0);
        paymentService = new PaymentServiceee(new ApplePayPaymenttt());
        paymentService.processPayment(200.0);
        // We only add a new implementation.
        // PaymentService remains unchanged.
    }
}


