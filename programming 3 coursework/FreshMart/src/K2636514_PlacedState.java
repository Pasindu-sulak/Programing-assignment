 
public class K2636514_PlacedState implements K2636514_OrderState {
    public String getName() { return "Placed"; }

    public void next(K2636514_Order order) {
        order.setState(new K2636514_OutForDeliveryState());
    }

    public void cancel(K2636514_Order order) {
        order.returnStockToInventory();
        order.setState(new K2636514_CancelledState());
    }
}
