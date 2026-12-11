package gardenserviceapp;

/**
 * Performs VAT (15%), discount (5%), and total calculations for a given price.
 */
public class Calculation implements ICalculation {

    private static final double VAT_RATE = 0.15;
    private static final double DISCOUNT_RATE = 0.05;
    private final double price;

    public Calculation(double price) {
        this.price = price;
    }

    @Override
    public double GetVat() {
        return price * VAT_RATE;
    }

    @Override
    public double GetDiscount() {
        return price * DISCOUNT_RATE;
    }

    @Override
    public double GetTotal() {
        return (price - GetDiscount()) + GetVat();
    }

    public double getPrice() {
        return price;
    }
}