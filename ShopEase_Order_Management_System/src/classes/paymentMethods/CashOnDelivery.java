package classes.paymentMethods;

// The customer pays the courier in cash when the order arrives
public class CashOnDelivery implements PaymentInterface {
    private static final double CASH_ON_DELIVERY_FEE = 25.0;
    private static final double CASH_ON_DELIVERY_MAX_AMOUNT = 5000.0;

    public CashOnDelivery() {}

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public boolean pay(double amount) {
        return ( amount > 0.0 ) && ( amount <= CASH_ON_DELIVERY_MAX_AMOUNT );
    }

    @Override
    public double calculateFee(double orderTotal) {
        return CASH_ON_DELIVERY_FEE;
    }
}
