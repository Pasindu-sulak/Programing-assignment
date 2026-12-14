 
public class K2636514_OutForDeliveryState implements K2636514_OrderState {
    public String getName() { return "Out for Delivery"; }

    public void next(K2636514_Order order) {
        order.setState(new K2636514_DeliveredState());
    }

    public void cancel(K2636514_Order order) {
        System.out.println("   Cannot cancel: the order is already Out for Delivery.");
    }
}
