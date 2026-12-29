package classes.orderItem;

import classes.products.Product;

public class OrderItem {
    public static final int MIN_ITEM_QUANTITY = 1;
    public static final int MAX_ITEM_QUANTITY = 50;

    // The product ordered on this line
    private final Product product;
    // Number of units of this product
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if ( product == null ) {
            throw new IllegalArgumentException( "Invalid product entered for this order item!! Product must not be null" );
        }
        if ( quantity < MIN_ITEM_QUANTITY || quantity > MAX_ITEM_QUANTITY ) {
            throw new IllegalArgumentException( "Invalid quantity entered!! Quantity must be between " + MIN_ITEM_QUANTITY + " and " + MAX_ITEM_QUANTITY );
        }
        this.product = product;
        this.quantity = quantity;
    }

    // Returns the total price of the line
    public double getTotal() {
        return this.product.calculateItemTotal(this.quantity);
    }

    public void increaseQuantity(int extra) {
        if ( extra < MIN_ITEM_QUANTITY ) {
            throw new IllegalArgumentException( "Invalid quantity entered!! Extra quantity must be at least " + MIN_ITEM_QUANTITY );
        }

        if ( ( this.quantity + extra ) > MAX_ITEM_QUANTITY ) {
            throw new IllegalArgumentException( "Sorry!! Cannot add the requested amount to the item as it will exceed the maximum amount" );
        }

        this.quantity += extra;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
