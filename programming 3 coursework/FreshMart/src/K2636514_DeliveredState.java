 
public class K2636514_DeliveredState implements K2636514_OrderState {
    public String getName() { return "Delivered"; }

    public void next(K2636514_Order order) {
        System.out.println("   The order is already Delivered.");
    }

    public void cancel(K2636514_Order order) {
        System.out.println("   Cannot cancel: the order is already Delivered.");
    }
}
