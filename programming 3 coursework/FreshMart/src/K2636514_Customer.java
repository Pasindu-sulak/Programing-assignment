 
public class K2636514_Customer implements K2636514_OrderObserver {
    private String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String email;

    public K2636514_Customer(String nic, String fullName, String contactNumber,
                             String deliveryAddress, String email) {
        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
    }

    public void update(String message) {
        System.out.println("   >> NOTIFICATION to " + fullName + " (" + email + "): " + message);
    }

    public String getNic() { return nic; }
    public String getFullName() { return fullName; }
    public String getContactNumber() { return contactNumber; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getEmail() { return email; }

    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}
