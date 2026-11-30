public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        Product p1 = new Product("P001", "Laptop", 5000, 10, 3);
        Product p2 = new Product("P002", "Mouse", 150, 20, 5);
        Product p3 = new Product("P003", "Keyboard", 250, 8, 2);
        Product p4 = new Product("P004", "Monitor", 1200, 5, 2);

        System.out.println("ADDING PRODUCTS");

        inventory.addProduct(p1);
        inventory.addProduct(p2);
        inventory.addProduct(p3);
        inventory.addProduct(p4);

        System.out.println("\nALL PRODUCTS");
        inventory.displayAllProducts();

        System.out.println("\nRECEIVING STOCK");

        inventory.receiveProduct("P001", 5);
        inventory.receiveProduct("P002", 10);

        System.out.println("\nSELLING STOCK");

        inventory.sellProduct("P001", 2);
        inventory.sellProduct("P003", 3);

        System.out.println("\nTESTING INSUFFICIENT STOCK");

        inventory.sellProduct("P004", 100);

        System.out.println("\nTESTING DUPLICATE PRODUCT ID");

        Product duplicate = new Product("P001", "Tablet", 2000, 5, 1);
        inventory.addProduct(duplicate);

        System.out.println("\nLOW STOCK PRODUCTS");

        inventory.displayLowStockProducts();

        System.out.println("\nTOTAL INVENTORY VALUE");

        System.out.println(
            "Total Value: " + inventory.calculateTotalInventoryValue()
        );
    }
}