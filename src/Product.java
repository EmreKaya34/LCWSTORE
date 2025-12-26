public abstract class Product {

    protected int id;
    protected String name;
    protected double basePrice;

    public Product(int id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public int getId() { return id; }
    public String getName() { return name; }


    public abstract double getFinalPrice();
    public abstract String getCategory();

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Category: " + getCategory() +
                ", Price: " + getFinalPrice();
    }
}
