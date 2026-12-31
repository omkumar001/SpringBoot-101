interface PaymentMethod {
    public void processPayment(int amount);
}

class CreditCarddPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
        System.out.println("Processing Credit Card for the payment of "+amount);
    }
}

class UpiiPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
       System.out.println("Processing UPI for the payment for "+amount);
    }
}

class WallettPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
        System.out.println("Processing Wallet for the payment for "+amount);
    }
}

class PaymentService {
    private final PaymentMethod paymentMethod;
    PaymentService(PaymentMethod paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    public void pay(int amount){
        paymentMethod.processPayment(amount);
        System.out.println("Paymement Successfull !!");
    }
}

public class PaymentRelationship {
    public static void main(String[] args) {
        PaymentService creditCardPayment = new PaymentService(new CreditCarddPayment());
        PaymentService upiPayment = new PaymentService(new UpiiPayment());
        PaymentService walletPayment = new PaymentService(new WallettPayment());
        creditCardPayment.pay(1000);
        upiPayment.pay(2000);
        walletPayment.pay(3000);
    }
}
