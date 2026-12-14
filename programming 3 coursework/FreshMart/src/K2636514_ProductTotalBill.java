import java.util.ArrayList;

 
public class K2636514_ProductTotalBill implements K2636514_Bill {
    private ArrayList<K2636514_OrderItem> items;

    public K2636514_ProductTotalBill(ArrayList<K2636514_OrderItem> items) {
        this.items = items;
    }

    public double getAmount() {
        double total = 0;
        for (K2636514_OrderItem item : items) {
            total = total + item.getLineTotal();
        }
        return total;
    }
}
