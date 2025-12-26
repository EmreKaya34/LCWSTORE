public interface CartService {
    void addToCart(int productId);
    void removeFromCart(int productId);
    void showCart();
    double getCartTotal();
    void checkout();
}
