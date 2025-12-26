import java.util.Scanner;

public class StoreController {

    private Store store = new Store();
    private ShoppingCart cart = new ShoppingCart(store);
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- LCW STORE ---");
            System.out.println("1. List Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. Show Cart");
            System.out.println("5. Checkout");
            System.out.println("0. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> store.listProducts();
                case 2 -> {
                    System.out.print("Product ID: ");
                    cart.addToCart(scanner.nextInt());
                }
                case 3 -> {
                    System.out.print("Product ID: ");
                    cart.removeFromCart(scanner.nextInt());
                }
                case 4 -> cart.showCart();
                case 5 -> cart.checkout();
                case 0 -> { return; }
            }
        }
    }
}
