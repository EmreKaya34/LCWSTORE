public class Jacket extends Product implements Discountable {

    public Jacket(int id) {
        super(id, "Jacket", 1999.99);
    }

    @Override
    public double getDiscountRate() {
        return 0.25;
    }

    @Override
    public double getFinalPrice() {
        return basePrice * (1 - getDiscountRate());
    }

    @Override
    public String getCategory() {
        return "Outerwear";
    }
}
