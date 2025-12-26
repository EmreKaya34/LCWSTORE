import java.util.*;

public class Store implements ProductService {

    private List<Product> products = new ArrayList<>();

    public Store() {
        seedProducts();
    }

    private void seedProducts() {
        products.add(new Pants(1));
        products.add(new TShirt(2));
        products.add(new Sweater(3));
        products.add(new Shoes(4));
        products.add(new Jacket(5));
    }

    @Override
    public void listProducts() {
        products.forEach(System.out::println);
    }

    @Override
    public Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
