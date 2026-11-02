interface PaymentMethod {
    public void processPayment(int amount);
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
        System.out.println("Proceesing Credit Card for the payment of "+amount);
    }
}

class UpiPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
       System.out.println("Proceesing UPI for the payment for "+amount);
    }
}

class WalletPayment implements PaymentMethod {
    @Override
    public void processPayment(int amount){
        System.out.println("Proceesing Wallet for the payment for "+amount);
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
        PaymentService creditCardPayment = new PaymentService(new CreditCardPayment());
        PaymentService upiPayment = new PaymentService(new UpiPayment());
        PaymentService walletPayment = new PaymentService(new WalletPayment());
        creditCardPayment.pay(1000);
        upiPayment.pay(2000);
        walletPayment.pay(3000);
    }
}
