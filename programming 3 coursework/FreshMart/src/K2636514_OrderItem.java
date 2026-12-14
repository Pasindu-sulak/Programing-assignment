 
public class K2636514_OrderItem {
    private K2636514_Product product;
    private int quantity;

    public K2636514_OrderItem(K2636514_Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public K2636514_Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public double getLineTotal() {
        return product.getUnitPrice() * quantity;
    }
}
