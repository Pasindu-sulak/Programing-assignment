import java.util.ArrayList;

 
 
public class K2636514_DiscountDecorator implements K2636514_Bill {
    private K2636514_Bill wrapped;
    private ArrayList<K2636514_OrderItem> items;

    public K2636514_DiscountDecorator(K2636514_Bill wrapped, ArrayList<K2636514_OrderItem> items) {
        this.wrapped = wrapped;
        this.items = items;
    }

    public double getAmount() {
        double productTotal = wrapped.getAmount();
        if (productTotal <= 10000) {
            return productTotal;       
        }
        double discount = 0;
        for (K2636514_OrderItem item : items) {
            double rate = item.getProduct().getPricing().getDiscountRate();
            discount = discount + item.getLineTotal() * rate;
        }
        return productTotal - discount;
    }
}
