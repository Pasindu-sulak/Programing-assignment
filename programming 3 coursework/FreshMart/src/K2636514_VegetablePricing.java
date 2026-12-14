 
public class K2636514_VegetablePricing implements K2636514_PricingStrategy {
    public double getDeliveryFee() { return 300; }
    public double getMinimumOrderValue() { return 2000; }
    public double getDiscountRate() { return 0.05; }
    public double getTaxRate() { return 0.05; }
}
