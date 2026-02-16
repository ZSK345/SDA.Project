package roomallocation;

// Adapter Pattern
class OldPaymentSystem {
    public void makePayment(double amount){
        System.out.println("Payment of Rs. " + amount + " processed.");
    }
}

public class PaymentAdapter {

    private OldPaymentSystem oldSystem = new OldPaymentSystem();

    public void pay(double amount){
        oldSystem.makePayment(amount);
    }
}