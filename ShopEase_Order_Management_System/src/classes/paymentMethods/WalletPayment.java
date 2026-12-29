package classes.paymentMethods;

import classes.utils.CommonArgsChecks;

// A simulated mobile wallet linked to a phone number
public class WalletPayment implements PaymentMethod {
    private static final int PHONE_NUMBER_DIGITS_NUM = 11;
    private static final String PHONE_NUMBER_START_DIGITS = "01";

    // The wallet's phone number
    private final String phoneNumber;
    // Money currently in the wallet
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if (CommonArgsChecks.isInvalidStringArg(phoneNumber)) {
            throw new IllegalArgumentException( "Invalid Phone Number Entered!! Phone number must not be null nor blank" );
        }

        String trimmedPhoneNumber = phoneNumber.trim();
        if ( trimmedPhoneNumber.length() != PHONE_NUMBER_DIGITS_NUM ) {
            throw new IllegalArgumentException( "Invalid Phone Number Entered!! Phone number must have exactly " + PHONE_NUMBER_DIGITS_NUM + " digits" );
        }
        if ( CommonArgsChecks.isInvalidDigitString(trimmedPhoneNumber) ) {
            throw new IllegalArgumentException( "Invalid Phone Number Entered!! Phone number must contain only digits" );
        }
        if ( !trimmedPhoneNumber.startsWith(PHONE_NUMBER_START_DIGITS) ) {
            throw new IllegalArgumentException( "Invalid Phone Number Entered!! Phone number must start with " + PHONE_NUMBER_START_DIGITS );
        }

        if ( balance < 0 ) {
            throw new IllegalArgumentException( "Invalid Balance Entered for this wallet!! Balance must not be a negative value" );
        }

        this.phoneNumber = trimmedPhoneNumber;
        this.balance = balance;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String getName() {
        return ( "Wallet " + this.phoneNumber );
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0;
    }

    @Override
    public boolean pay(double amount) {
        if ( amount <= 0.0 ) {
            throw new IllegalArgumentException( "Amount to be paid must be a positive non-zero value. Input amount = " + amount );
        }
        if ( amount > this.balance ) {
            throw new IllegalArgumentException(
                    "Amount to be paid exceeded the balance of this wallet. Input amount = "
                            + amount + ". Balance = " + this.balance
            );
        }
        this.balance -= amount;
        return true;
    }
}
