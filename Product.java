public class Product {
    private String productId;
    private String productName;
    private double unitPrice;
    private int quantityInStock;
    private int reorderLevel;
    public Product(String productId, String productName,
                   double unitPrice, int quantityInStock,
                   int reorderLevel) {

        this.productId = productId;
        this.productName = productName;

        if (unitPrice > 0) {
            this.unitPrice = unitPrice;
        } else {
            throw new IllegalArgumentException(
                "Unit price must be greater than zero."
            );
        }

        this.quantityInStock = quantityInStock;

        if (reorderLevel >= 0) {
            this.reorderLevel = reorderLevel;
        } else {
            throw new IllegalArgumentException(
                "Reorder level cannot be negative."
            );
        }
    }
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice > 0) {
            this.unitPrice = unitPrice;
        } else {
            System.out.println("Price must be greater than zero.");
        }
    }
    public void setReorderLevel(int reorderLevel) {
        if (reorderLevel >= 0) {
            this.reorderLevel = reorderLevel;
        } else {
            System.out.println("Reorder level cannot be negative.");
        }
    }
    public void receiveStock(int quantity) {
        if (quantity > 0) {
            quantityInStock += quantity;
            System.out.println("Stock received successfully.");
        } else {
            System.out.println("Quantity must be greater than zero.");
        }
    }
    public void sellStock(int quantity) {
        if (quantity > 0 && quantity <= quantityInStock) {
            quantityInStock -= quantity;
            System.out.println("Stock sold successfully.");
        } else if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
        } else {
            System.out.println("Insufficient stock!");
        }
    }
    public double getStockValue() {
        return unitPrice * quantityInStock;
    }
    public boolean isLowStock() {
        return quantityInStock <= reorderLevel;
    }
    @Override
    public String toString() {
        return "Product ID: " + productId +
                "\nProduct Name: " + productName +
                "\nUnit Price: " + unitPrice +
                "\nQuantity in Stock: " + quantityInStock +
                "\nReorder Level: " + reorderLevel +
                "\nStock Value: " + getStockValue() +
                "\nLow Stock: " + isLowStock();
    }
}