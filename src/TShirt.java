public class TShirt extends Product implements Discountable {

    public TShirt(int id) {
        super(id, "T-Shirt", 299.99);
    }

    @Override
    public double getDiscountRate() {
        return 0.20;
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
