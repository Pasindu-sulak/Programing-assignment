import java.util.ArrayList;

 
 
public class K2636514_DeliveryFeeDecorator implements K2636514_Bill {
    private K2636514_Bill wrapped;
    private ArrayList<K2636514_OrderItem> items;

    public K2636514_DeliveryFeeDecorator(K2636514_Bill wrapped, ArrayList<K2636514_OrderItem> items) {
        this.wrapped = wrapped;
        this.items = items;
    }

    public double getAmount() {
        double fee = 0;
        for (K2636514_OrderItem item : items) {
            double itemFee = item.getProduct().getPricing().getDeliveryFee();
            if (itemFee > fee) {
                fee = itemFee;
            }
        }
        return wrapped.getAmount() + fee;
    }
}
