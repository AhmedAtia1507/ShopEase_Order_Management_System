package classes.order;

import classes.orderItem.OrderItem;
import classes.paymentMethods.PaymentMethod;
import classes.products.Product;
import classes.utils.CommonArgsChecks;
import enums.OrderStatus;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// The center of the system
public class Order {

    // Unique ID given by the constructor
    private final String orderId;
    // Name of the customer.
    private final String customerName;
    // The lines of the order. Map product ID to the Order item line
    private final Map<String, OrderItem> items;
    // Current Status of the order
    private OrderStatus status;
    // Name of the payment method that was used.
    private String paymentMethodName;
    // Fee charged by the payment method.
    private double paymentFee;
    // Total amount actually charged (order total + fee).
    private double amountPaid;

    public Order(String orderId, String customerName) {
        if (CommonArgsChecks.isInvalidStringArg(orderId)) {
            throw new IllegalArgumentException( "Invalid Order ID entered!! Order ID must not be null nor blank" );
        }
        if ( CommonArgsChecks.isInvalidStringArg(customerName) ) {
            throw new IllegalArgumentException( "Invalid Customer name entered!! Customer name must not be null nor blank" );
        }

        this.orderId = orderId.trim();
        this.customerName = customerName.trim();
        
        // At first, I used the normal HashMap class and it was working fine
        // But the order of the items was not guaranteed to be the same and that appeared in getItems() method return
        // I searched for a solution and i found that the LinkedHashMap is the same as the HashMap but keeps track of the order by adding two parameters to the node:
        // previous and next ---> linking them in order
        items = new LinkedHashMap<>();
        status = OrderStatus.PENDING;
        paymentMethodName = "";
        paymentFee = 0.0;
        amountPaid = 0.0;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items.values());
    }

    public String getCustomerName() {
        return customerName;
    }

    private void isAllowedStateChange(OrderStatus status) {
        if ( !this.status.canMoveTo(status) ) {
            throw new IllegalStateException(  "Changing the order " + this.orderId + " state from " + this.status + " to " + status + " is not allowed" );
        }
    }

    // Adds a product to the order, or adds more units of a product that is already in it.
    public OrderItem addItem(Product product, int quantity ) {
        if ( !this.status.equals(OrderStatus.PENDING) ) {
            throw new IllegalStateException( "Items can only be changed while the order is PENDING. Current status: " + this.status );
        }
        if ( product == null ) {
            throw new IllegalArgumentException( "Invalid Product Entered!! Product must not be null" );
        }
        if ( quantity < OrderItem.MIN_ITEM_QUANTITY || quantity > OrderItem.MAX_ITEM_QUANTITY ) {
            throw new IllegalArgumentException( "Invalid quantity entered!! Quantity must be between " + OrderItem.MIN_ITEM_QUANTITY + " and " + OrderItem.MAX_ITEM_QUANTITY );
        }

        OrderItem foundItem = this.items.get(product.getId().toUpperCase());
        if ( foundItem == null ) {
            foundItem = new OrderItem(product, quantity);
            items.put(product.getId().toUpperCase(), foundItem);
        }
        else {
            foundItem.increaseQuantity(quantity);
        }

        return foundItem;
    }

    // Removes a whole line from the order
    public void removeItem(String productId) {
        if ( CommonArgsChecks.isInvalidStringArg(productId) ) {
            throw new IllegalArgumentException("Invalid product ID");
        }
        if ( !this.status.equals(OrderStatus.PENDING) ) {
            throw new IllegalStateException( "Items can only be changed while the order is PENDING. Current status: " + this.status );
        }
        if ( !items.containsKey(productId.toUpperCase()) ) {
            throw new IllegalArgumentException( "Product " + productId + " is not in order " + this.orderId );
        }
        items.remove(productId.toUpperCase());
    }

    // Returns the order total: the sum of the totals of all lines.
    public double calculateTotal() {
        double sum = 0.0;
        for ( OrderItem item : items.values() ) {
            sum += item.getTotal();
        }
        return sum;
    }

    // Pays for the order with any payment method.
    public boolean pay(PaymentMethod method) {
        if ( method == null ) {
            throw new IllegalArgumentException( "Invalid payment method entered!! Payment method must not be null");
        }
        isAllowedStateChange(OrderStatus.PAID);
        if ( items.isEmpty() ) {
            throw new IllegalStateException( "Cannot pay for an empty order" );
        }

        double orderTotal = this.calculateTotal();
        double paymentFee = method.calculateFee(orderTotal);

        // If the payment is a success, update the fields with the payment details
        if ( method.pay(orderTotal + paymentFee) ) {
            paymentMethodName = method.getName();
            this.paymentFee = paymentFee;
            this.amountPaid = orderTotal + paymentFee;
            this.status = OrderStatus.PAID;
            return true;
        }
        else {
            return false;
        }
    }

    // Marks the order as shipped.
    public void ship() {
        isAllowedStateChange(OrderStatus.SHIPPED);
        this.status = OrderStatus.SHIPPED;
    }

    // Marks the order as delivered.
    public void deliver() {
        isAllowedStateChange(OrderStatus.DELIVERED);
        this.status = OrderStatus.DELIVERED;
    }

    // Cancels the order and returns how much money must be refunded.
    public double cancel() {
        isAllowedStateChange(OrderStatus.CANCELLED);
        this.status = OrderStatus.CANCELLED;
        // Return only the order total without the fee
        return ( this.amountPaid - this.paymentFee );
    }
}
