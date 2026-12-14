import java.time.LocalDate;
import java.util.ArrayList;

 
 
 
public class K2636514_OrderBuilder {
    private K2636514_Customer customer;
    private ArrayList<K2636514_OrderItem> items = new ArrayList<>();
    private LocalDate deliveryDate;
    private String timeSlot;

    public void setCustomer(K2636514_Customer customer) {
        this.customer = customer;
    }

    public void addItem(K2636514_Product product, int quantity) {
        items.add(new K2636514_OrderItem(product, quantity));
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public K2636514_Order build() {
        if (items.isEmpty()) {
            System.out.println("Order rejected: an order must contain at least one product.");
            return null;
        }

        double productTotal = 0;
        double highestMinimum = 0;
        for (K2636514_OrderItem item : items) {
            K2636514_Product p = item.getProduct();
            if (item.getQuantity() <= 0) {
                System.out.println("Order rejected: quantity must be at least 1 for " + p.getProductName() + ".");
                return null;
            }
            if (!p.getStockStatus().equals("In Stock")) {
                System.out.println("Order rejected: " + p.getProductName() + " is not In Stock (" + p.getStockStatus() + ").");
                return null;
            }
            if (item.getQuantity() > p.getQuantity()) {
                System.out.println("Order rejected: only " + p.getQuantity() + " units of " + p.getProductName() + " are available.");
                return null;
            }
            productTotal = productTotal + item.getLineTotal();

            double minimum = p.getPricing().getMinimumOrderValue();
            if (minimum > highestMinimum) {
                highestMinimum = minimum;
            }
        }

        if (!deliveryDate.isAfter(LocalDate.now())) {
            System.out.println("Order rejected: same-day or past-date delivery is not allowed.");
            return null;
        }
        if (timeSlot == null) {
            System.out.println("Order rejected: a delivery time slot is required.");
            return null;
        }
        if (productTotal < highestMinimum) {
            System.out.println("Order rejected: order value LKR " + productTotal
                    + " is below the minimum order value of LKR " + highestMinimum + ".");
            return null;
        }

        return new K2636514_Order(customer, items, deliveryDate, timeSlot);
    }
}
