package classes.products;

// A breakable product that needs special packaging for every unit
public class FragileProduct extends Product {
    // Extra cost of packaging one unit (>= 0)
    private double packagingFee;

    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
        this.setPackagingFee(packagingFee);
    }

    public double getPackagingFee() {
        return packagingFee;
    }

    public void setPackagingFee(double packagingFee) {
        if ( packagingFee < 0 ) {
            throw new IllegalArgumentException( "Invalid Packaging fee entered for this product!! Packaging fee must be greater than 0" );
        }
        this.packagingFee = packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        checkValidQuantity(quantity);
        return ( quantity * ( this.getBasePrice() + this.packagingFee ) );
    }

    @Override
    public String getPricingNote() {
        return ( "+ " + String.format("%.2f", this.packagingFee) + " packaging fee per unit" );
    }
}
