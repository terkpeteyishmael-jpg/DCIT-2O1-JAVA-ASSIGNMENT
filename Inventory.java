import java.util.ArrayList;

public class Inventory {
    private ArrayList<Product> products;
    public Inventory() {
        products = new ArrayList<>();
    }
    public void addProduct(Product product) {

        if (findProduct(product.getProductId()) != null) {
            System.out.println("Product ID already exists!");
        } else {
            products.add(product);
            System.out.println("Product added successfully.");
        }
    }
    public Product findProduct(String productId) {

        for (Product product : products) {

            if (product.getProductId().equals(productId)) {
                return product;
            }
        }

        return null;
    }
    public void receiveProduct(String productId, int quantity) {

        Product product = findProduct(productId);

        if (product != null) {
            product.receiveStock(quantity);
        } else {
            System.out.println("Product not found.");
        }
    }
    public void sellProduct(String productId, int quantity) {

        Product product = findProduct(productId);

        if (product != null) {
            product.sellStock(quantity);
        } else {
            System.out.println("Product not found.");
        }
    }
    public void displayAllProducts() {

        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        for (Product product : products) {
            System.out.println("--------------------");
            System.out.println(product);
        }
    }
    public void displayLowStockProducts() {

        boolean found = false;

        for (Product product : products) {

            if (product.isLowStock()) {
                System.out.println("--------------------");
                System.out.println(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products.");
        }
    }
    public double calculateTotalInventoryValue() {

        double total = 0;

        for (Product product : products) {
            total += product.getStockValue();
        }

        return total;
    }
}