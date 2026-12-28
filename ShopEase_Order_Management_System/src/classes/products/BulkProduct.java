package classes.products;

// Product that becomes cheaper when bought in large quantities
public class BulkProduct extends Product {
    private static final int MAX_BULK_THRESHOLD = 2;
    private static final double MAX_BULK_DISCOUNT_PERCENT = 50.0;

    // The minimum quantity needed to get the discount (>= MAX_BULK_THRESHOLD)
    private int bulkThreshold;
    // The discount percentage applied when the threshold is reached (> 0 && <= MAX_BULK_DISCOUNT_PERCENT)
    private double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        this.setBulkThreshold(bulkThreshold);
        this.setDiscountPercent(discountPercent);
    }

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    public void setBulkThreshold(int bulkThreshold) {
        if ( bulkThreshold < MAX_BULK_THRESHOLD ) {
            throw new IllegalArgumentException( "Invalid Bulk Threshold entered for this product!! Bulk threshold must be at least 2" );
        }
        this.bulkThreshold = bulkThreshold;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        if ( discountPercent <= 0 || discountPercent > MAX_BULK_DISCOUNT_PERCENT ) {
            throw new IllegalArgumentException( "Invalid discount percentage entered for this product!! Discount percentage must be greater than 0% and at most 50%" );
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public String getPricingNote() {
        return ( String.format( "%.2f", this.discountPercent ) + "% off when buying " + this.bulkThreshold + " or more" );
    }

    @Override
    public double calculateItemTotal(int quantity) {
        checkValidQuantity(quantity);
        double totalAmount = quantity * this.getBasePrice();
        if ( quantity >= this.bulkThreshold ) {
            totalAmount -= ( ( totalAmount * discountPercent ) / 100 );
        }
        return totalAmount;
    }
}
