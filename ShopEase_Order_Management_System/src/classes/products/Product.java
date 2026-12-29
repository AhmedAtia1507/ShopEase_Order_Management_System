package classes.products;

import classes.utils.CommonArgsChecks;

public abstract class Product {
    private final String id;
    private final String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        if ( CommonArgsChecks.isInvalidStringArg(id) ) {
            throw new IllegalArgumentException( "Invalid ID entered!! ID must not be blank nor null" );
        }
        if ( CommonArgsChecks.isInvalidStringArg(name) ) {
            throw new IllegalArgumentException( "Invalid name entered!! Name must not be blank nor null" );
        }
        if ( basePrice <= 0 ) {
            throw new IllegalArgumentException( "Invalid base price entered!! Base price must be greater than 0" );
        }

        this.id = id.trim();
        this.name = name.trim();
        this.basePrice = basePrice;
    }

    protected void checkValidQuantity(int quantity) {
        if ( quantity < 1 ) {
            throw new IllegalArgumentException( "Invalid quantity entered!! Quantity must be at least 1" );
        }
    }

    public String getId() {
        return id;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getName() {
        return name;
    }

    // Returns the total price for buying quantity units of this product
    public abstract double calculateItemTotal(int quantity);

    // Returns a short sentence describing this product’s pricing rule
    public abstract String getPricingNote();
}
