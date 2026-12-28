package classes.products;

import classes.utils.CommonArgsChecks;

public abstract class Product {
    private final String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        if ( CommonArgsChecks.isInvalidStringArg(id) ) {
            throw new IllegalArgumentException( "Invalid ID entered!! ID must not be blank nor null" );
        }
        this.id = id.trim();

        setName(name);
        setBasePrice(basePrice);
    }

    protected void checkValidQuantity(int quantity) {
        if ( quantity < 1 ) {
            throw new IllegalArgumentException( "Invalid quantity entered!! Quantity must be greater than 1" );
        }
    }

    public String getId() {
        return id;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if ( basePrice <= 0 ) {
            throw new IllegalArgumentException( "Invalid base price entered!! Base price must be greater than 0" );
        }
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if ( CommonArgsChecks.isInvalidStringArg(name) ) {
            throw new IllegalArgumentException( "Invalid name entered!! Name must not be blank nor null" );
        }
        this.name = name.trim();
    }

    // Returns the total price for buying quantity units of this product
    public abstract double calculateItemTotal(int quantity);

    // Returns a short sentence describing this product’s pricing rule
    public abstract String getPricingNote();
}
