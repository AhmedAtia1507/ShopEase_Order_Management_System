package classes.paymentMethods;

import classes.utils.CommonArgsChecks;

// Simulated Debit or Credit card
public class CardPayment implements PaymentMethod {
    private static final int CARD_NUMBER_LENGTH = 16;
    private static final double CARD_FEE_PERCENT = 2.0;

    // Name printed on the card
    private final String cardHolderName;
    // The card number, exactly CARD_NUMBER_LENGTH numbers all digits
    private final String cardNumber;
    // How much money can still be spent with this card (must be greater than 0 at first)
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (CommonArgsChecks.isInvalidStringArg(cardHolderName)) {
            throw new IllegalArgumentException( "Invalid Card Holder Name Entered!! Must not be null nor blank" );
        }
        if (CommonArgsChecks.isInvalidStringArg(cardNumber)) {
            throw new IllegalArgumentException( "Invalid Card Number Entered!! Must not be null nor blank" );
        }

        String trimmedCardNumber = cardNumber.trim();
        if ( trimmedCardNumber.length() != CARD_NUMBER_LENGTH ) {
            throw new IllegalArgumentException( "Invalid Card Number Length Entered!! Must be equal to " + CARD_NUMBER_LENGTH);
        }
        if ( CommonArgsChecks.isInvalidDigitString(trimmedCardNumber) ) {
            throw new IllegalArgumentException( "Invalid Card Number Entered!! Card Number must be all digits" );
        }

        if ( availableLimit <= 0 ) {
            throw new IllegalArgumentException( "Invalid Available Limit Entered for this card!! Must be greater than 0" );
        }

        this.cardHolderName = cardHolderName.trim();
        this.cardNumber = trimmedCardNumber;
        this.availableLimit = availableLimit;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public double getAvailableLimit() {
        return availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending " + cardNumber.substring((cardNumber.length() - 4) );
    }

    @Override
    public boolean pay(double amount) {
        if ( amount <= 0.0 ) {
            throw new IllegalArgumentException( "Amount to be paid must be a positive non-zero value. Input amount = " + amount );
        }
        if ( amount > this.availableLimit ) {
            throw new IllegalArgumentException(
                    "Amount to be paid exceeded the max limit of this card. Input amount = "
                            + amount + ". Max Limit = " + this.availableLimit
            );
        }
        this.availableLimit -= amount;
        return true;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return ( orderTotal * ( CARD_FEE_PERCENT / 100 ) );
    }
}
