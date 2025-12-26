import java.util.*;

public class ShoppingCart implements CartService {

    private List<Product> cartItems = new ArrayList<>();
    private Store store;

    public ShoppingCart(Store store) {
        this.store = store;
    }

    @Override
    public void addToCart(int productId) {
        Product product = store.findProductById(productId);
        if (product != null) {
            cartItems.add(product);
            System.out.println("Added to cart: " + product.getName());
        }
    }

    @Override
    public void removeFromCart(int productId) {
        Iterator<Product> iterator = cartItems.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId() == productId) {
                iterator.remove();
                return;
            }
        }
    }

    @Override
    public void showCart() {
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        cartItems.forEach(System.out::println);
    }

    @Override
    public double getCartTotal() {
        double total = 0;
        for (Product p : cartItems) {
            total += p.getFinalPrice();
        }
        return total;
    }

    @Override
    public void checkout() {
        System.out.println("Total payment: " + getCartTotal());
        cartItems.clear();
    }
}
