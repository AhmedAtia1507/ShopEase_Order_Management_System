package classes.paymentMethods;

// The customer pays the courier in cash when the order arrives
public class CashOnDelivery implements PaymentMethod {
    private static final double CASH_ON_DELIVERY_FEE = 25.0;
    private static final double CASH_ON_DELIVERY_MAX_AMOUNT = 5000.0;

    public CashOnDelivery() {}

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public boolean pay(double amount) {
        if ( amount <= 0.0 ) {
            throw new IllegalArgumentException( "Amount to be paid must be a positive non-zero value. Input amount = " + amount );
        }
        if ( amount > CASH_ON_DELIVERY_MAX_AMOUNT ) {
            throw new IllegalArgumentException(
                    "Amount to be paid exceeded the max amount allowed to paid with cash. Input amount = "
                    + amount + ". Max Limit = " + CASH_ON_DELIVERY_MAX_AMOUNT
            );
        }

        return true;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return CASH_ON_DELIVERY_FEE;
    }
}
