package classes.products;

// Product sold at its base price
public class RegularProduct extends Product {

    public RegularProduct(String id, String name, double basePrice) {
        super(id, name, basePrice);
    }

    @Override
    public double calculateItemTotal(int quantity) {
        checkValidQuantity(quantity);
        return this.getBasePrice() * quantity;
    }

    @Override
    public String getPricingNote() {
        return "Standard price";
    }
}
