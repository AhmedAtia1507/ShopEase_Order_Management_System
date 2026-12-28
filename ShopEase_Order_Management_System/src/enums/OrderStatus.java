package enums;

// Enum to represent current order status
public enum OrderStatus {
    DELIVERED( "Cancelled" ),
    CANCELLED( "Delivered to the customer" ),
    SHIPPED( "On the way to the customer" ),
    PAID( "Paid, waiting to be shipped" ),
    PENDING("Waiting for payment" );

    // Label for each status to define what each state means
    private final String label;

    OrderStatus( String label ) {
        this.label = label;
    }

    public String getLabel() {
        return this.label;
    }

    public boolean canMoveTo(OrderStatus status) {
        if ( status == null ) {
            return false;
        }

        switch (this) {
            case OrderStatus.PENDING -> {
                return ( status.equals(OrderStatus.PAID) || status.equals(OrderStatus.CANCELLED) );
            }
            case OrderStatus.PAID -> {
                return ( status.equals(OrderStatus.SHIPPED) || status.equals(OrderStatus.CANCELLED) );
            }
            case OrderStatus.SHIPPED -> {
                return ( status.equals(OrderStatus.DELIVERED) );
            }
            default -> {
                return false;
            }
        }
    }
}
