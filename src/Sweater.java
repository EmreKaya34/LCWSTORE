public class Sweater extends Product implements Discountable {

    public Sweater(int id) {
        super(id, "Sweater", 999.99);
    }

    @Override
    public double getDiscountRate() {
        return 0.30;
    }

    @Override
    public double getFinalPrice() {
        return basePrice * (1 - getDiscountRate());
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }
}
