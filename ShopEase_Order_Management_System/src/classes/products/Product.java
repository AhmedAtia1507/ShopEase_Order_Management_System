package classes.products;

public abstract class Product {
    private String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        setId(id);
        setName(name);
        setBasePrice(basePrice);
    }

    private boolean isInvalidString(String str) {
        return ( str == null ) || ( str.isBlank() );
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if ( isInvalidString(id) ) {
            throw new IllegalArgumentException( "Invalid ID entered!! ID must not be blank nor null" );
        }
        this.id = id;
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
        if ( isInvalidString(name) ) {
            throw new IllegalArgumentException( "Invalid name entered!! Name must not be blank nor null" );
        }
        this.name = name;
    }

    // Returns the total price for buying quantity units of this product
    public abstract double calculateItemTotal(int quantity);

    // Returns a short sentence describing this product’s pricing rule
    public abstract String getPricingNote();
}
