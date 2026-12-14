import java.time.LocalDate;
import java.util.ArrayList;

public class K2636514_Order {
    private int orderId;
    private K2636514_Customer customer;
    private ArrayList<K2636514_OrderItem> items;
    private LocalDate deliveryDate;
    private String timeSlot;

     
    private K2636514_OrderState state;

     
    private ArrayList<K2636514_OrderObserver> observers = new ArrayList<>();

     
    private K2636514_Bill productTotalBill;
    private K2636514_Bill discountBill;
    private K2636514_Bill deliveryBill;
    private K2636514_Bill taxBill;

     
    public K2636514_Order(K2636514_Customer customer, ArrayList<K2636514_OrderItem> items,
                          LocalDate deliveryDate, String timeSlot) {
        this.customer = customer;
        this.items = items;
        this.deliveryDate = deliveryDate;
        this.timeSlot = timeSlot;
        this.state = new K2636514_PlacedState();
        observers.add(customer);

         
        productTotalBill = new K2636514_ProductTotalBill(items);
        discountBill = new K2636514_DiscountDecorator(productTotalBill, items);
        deliveryBill = new K2636514_DeliveryFeeDecorator(discountBill, items);
        taxBill = new K2636514_TaxDecorator(deliveryBill, items);
    }

     
    public void notifyObservers(String message) {
        for (K2636514_OrderObserver observer : observers) {
            observer.update(message);
        }
    }

     
    public void setState(K2636514_OrderState newState) {
        this.state = newState;
        notifyObservers("Order #" + orderId + " is now: " + newState.getName());
    }

    public void moveToNextState() { state.next(this); }

    public void cancelOrder() { state.cancel(this); }

    public void returnStockToInventory() {
        for (K2636514_OrderItem item : items) {
            K2636514_Product p = item.getProduct();
            p.setQuantity(p.getQuantity() + item.getQuantity());
        }
    }

     
    public double getFinalAmount() {
        return taxBill.getAmount();
    }

    public void printInvoice() {
        double productTotal = productTotalBill.getAmount();
        double afterDiscount = discountBill.getAmount();
        double afterDelivery = deliveryBill.getAmount();
        double finalAmount = taxBill.getAmount();

         
        double discount = productTotal - afterDiscount;
        double deliveryFee = afterDelivery - afterDiscount;
        double tax = finalAmount - afterDelivery;

        System.out.println();
        System.out.println("=========== FRESHMART INVOICE ===========");
        System.out.println("Order No : " + orderId + "   Status: " + state.getName());
        System.out.println("Customer : " + customer.getFullName() + " (NIC " + customer.getNic() + ")");
        System.out.println("Contact  : " + customer.getContactNumber() + " | " + customer.getEmail());
        System.out.println("Address  : " + customer.getDeliveryAddress());
        System.out.println("Delivery : " + deliveryDate + " " + timeSlot);
        System.out.println("-----------------------------------------");
        System.out.println("ID | Name | Category | Unit Price | Qty");
        for (K2636514_OrderItem item : items) {
            K2636514_Product p = item.getProduct();
            System.out.println(p.getProductId() + " | " + p.getProductName() + " | " + p.getCategory()
                    + " | " + p.getUnitPrice() + " | " + item.getQuantity());
        }
        System.out.println("-----------------------------------------");
        System.out.printf("Product total        : LKR %.2f%n", productTotal);
        System.out.printf("Discount applied     : LKR %.2f%n", discount);
        System.out.printf("Delivery fee         : LKR %.2f%n", deliveryFee);
        System.out.printf("Tax added            : LKR %.2f%n", tax);
        System.out.println("-----------------------------------------");
        System.out.printf("FINAL PAYABLE AMOUNT : LKR %.2f%n", finalAmount);
        System.out.println("=========================================");
    }

    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getOrderId() { return orderId; }
    public K2636514_Customer getCustomer() { return customer; }
    public ArrayList<K2636514_OrderItem> getItems() { return items; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getTimeSlot() { return timeSlot; }
    public String getStatusName() { return state.getName(); }
}
