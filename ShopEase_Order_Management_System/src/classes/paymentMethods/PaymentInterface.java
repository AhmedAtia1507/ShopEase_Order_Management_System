package classes.paymentMethods;

// Describes what each payment method must be able to do
public interface PaymentInterface {
    // Returns a short display name for the payment method
    String getName();
    // Returns the fee this method charges for paying an order of the given total.
    double calculateFee(double orderTotal);
    // Tries to take the given amount (the order total plus the fee)
    boolean pay(double amount);
}
