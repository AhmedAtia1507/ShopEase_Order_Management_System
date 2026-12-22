package enums;

public enum OrderStatus {
    DELIVERED( "Order is delivered successfully", null ),
    CANCELLED( "Order is cancelled by the customer", null ),
    SHIPPED( "Order is shipped successfully to the customer", new OrderStatus[]{OrderStatus.DELIVERED} ),
    PAID( "Order is paid successfully and waiting to be shipped", new OrderStatus[]{OrderStatus.SHIPPED, OrderStatus.CANCELLED} ),
    PENDING("A new order is created and pending payment", new OrderStatus[]{OrderStatus.PAID, OrderStatus.CANCELLED} );

    private final String label;
    private final OrderStatus[] allowedTransitions;

    OrderStatus( String label, OrderStatus[] allowedTransitions ) {
        this.label = label;
        this.allowedTransitions = allowedTransitions;
    }

    public String getLabel() {
        return this.label;
    }

    public boolean canMoveTo(OrderStatus status) {
        if ( allowedTransitions == null ) {
            return false;
        }

        for ( OrderStatus allowedTransition : allowedTransitions ) {
            if ( allowedTransition.equals(status) ) {
                return true;
            }
        }

        return false;
    }
}
