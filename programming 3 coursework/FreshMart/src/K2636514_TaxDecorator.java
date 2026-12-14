import java.util.ArrayList;

 
 
public class K2636514_TaxDecorator implements K2636514_Bill {
    private K2636514_Bill wrapped;
    private ArrayList<K2636514_OrderItem> items;

    public K2636514_TaxDecorator(K2636514_Bill wrapped, ArrayList<K2636514_OrderItem> items) {
        this.wrapped = wrapped;
        this.items = items;
    }

    public double getAmount() {
         
        double productTotal = new K2636514_ProductTotalBill(items).getAmount();

        double tax = 0;
        for (K2636514_OrderItem item : items) {
            K2636514_PricingStrategy pricing = item.getProduct().getPricing();
            double value = item.getLineTotal();
            if (productTotal > 10000) {
                value = value - value * pricing.getDiscountRate();
            }
            tax = tax + value * pricing.getTaxRate();
        }
        return wrapped.getAmount() + tax;
    }
}
