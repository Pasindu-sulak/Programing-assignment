 
public class K2636514_CancelledState implements K2636514_OrderState {
    public String getName() { return "Cancelled"; }

    public void next(K2636514_Order order) {
        System.out.println("   The order is Cancelled, so its status cannot change.");
    }

    public void cancel(K2636514_Order order) {
        System.out.println("   The order is already Cancelled.");
    }
}
