public class K2636514_Product {
    private String productId;
    private String productName;
    private String category;       
    private double unitPrice;
    private int quantity;
    private String stockStatus;    

    public K2636514_Product(String productId, String productName, String category,
                            double unitPrice, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        setQuantity(quantity);
    }

     
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        if (quantity <= 0) {
            stockStatus = "Out of Stock";
        } else if (quantity <= 10) {
            stockStatus = "Low Stock";
        } else {
            stockStatus = "In Stock";
        }
    }

     
    public K2636514_PricingStrategy getPricing() {
        if (category.equals("Vegetables")) {
            return new K2636514_VegetablePricing();
        } else if (category.equals("Fruits")) {
            return new K2636514_FruitPricing();
        } else if (category.equals("Dairy")) {
            return new K2636514_DairyPricing();
        } else {
            return new K2636514_HouseholdPricing();
        }
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public String getStockStatus() { return stockStatus; }

    public void setProductName(String productName) { this.productName = productName; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public void setStockStatus(String stockStatus) { this.stockStatus = stockStatus; }

    public String toString() {
        return productId + " | " + productName + " | " + category + " | LKR " + unitPrice
                + " | Qty: " + quantity + " | " + stockStatus;
    }
}
