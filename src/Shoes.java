public class Shoes extends Product {

    public Shoes(int id) {
        super(id, "Shoes", 1499.99);
    }

    @Override
    public double getFinalPrice() {
        return basePrice;
    }

    @Override
    public String getCategory() {
        return "Shoes";
    }
}
