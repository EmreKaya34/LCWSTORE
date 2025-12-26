public class Pants extends Product {

    public Pants(int id) {
        super(id, "Pants", 799.99);
    }

    @Override
    public double getFinalPrice() {
        return basePrice;
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }
}
