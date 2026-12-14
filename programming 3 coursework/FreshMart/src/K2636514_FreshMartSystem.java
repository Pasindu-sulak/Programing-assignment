import java.util.ArrayList;

 
 
public class K2636514_FreshMartSystem {
     
    private ArrayList<K2636514_Product> products = new ArrayList<>();
    private ArrayList<K2636514_Customer> customers = new ArrayList<>();
    private ArrayList<K2636514_Order> orders = new ArrayList<>();

    public K2636514_FreshMartSystem() {
         
        products.add(new K2636514_Product("V001", "Carrot (1kg)", "Vegetables", 450, 50));
        products.add(new K2636514_Product("V002", "Tomato (1kg)", "Vegetables", 600, 40));
        products.add(new K2636514_Product("F001", "Banana (1kg)", "Fruits", 350, 60));
        products.add(new K2636514_Product("F002", "Mango (1kg)", "Fruits", 900, 0));
        products.add(new K2636514_Product("D001", "Milk (1L)", "Dairy", 500, 30));
        products.add(new K2636514_Product("D002", "Cheese (200g)", "Dairy", 1500, 5));
        products.add(new K2636514_Product("H001", "Detergent (2kg)", "Household Essentials", 1800, 25));
        products.add(new K2636514_Product("H002", "Dish Soap (500ml)", "Household Essentials", 700, 40));
    }

     
    public void addProduct(String id, String name, String category, double price, int quantity) {
        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("Error: product ID and name cannot be empty.");
        } else if (findProductById(id) != null) {
            System.out.println("Error: a product with ID " + id + " already exists.");
        } else if (price <= 0) {
            System.out.println("Error: unit price must be greater than 0.");
        } else if (quantity < 0) {
            System.out.println("Error: quantity cannot be negative.");
        } else {
            products.add(new K2636514_Product(id, name, category, price, quantity));
            System.out.println("Product added.");
        }
    }

    public void updateProduct(String id, String name, double price) {
        K2636514_Product p = findProductById(id);
        if (p == null) {
            System.out.println("Error: product not found.");
        } else if (name.isEmpty()) {
            System.out.println("Error: product name cannot be empty.");
        } else if (price <= 0) {
            System.out.println("Error: unit price must be greater than 0.");
        } else {
            p.setProductName(name);
            p.setUnitPrice(price);
            System.out.println("Product updated.");
        }
    }

    public void removeProduct(String id) {
        K2636514_Product p = findProductById(id);
        if (p == null) {
            System.out.println("Error: product not found.");
        } else {
            products.remove(p);
            System.out.println("Product removed.");
        }
    }

    public void updateStockQuantity(String id, int quantity) {
        K2636514_Product p = findProductById(id);
        if (p == null) {
            System.out.println("Error: product not found.");
        } else if (quantity < 0) {
            System.out.println("Error: quantity cannot be negative.");
        } else {
            p.setQuantity(quantity);
            System.out.println("Stock quantity updated.");
        }
    }

    public void updateStockStatus(String id, String status) {
        K2636514_Product p = findProductById(id);
        if (p == null) {
            System.out.println("Error: product not found.");
        } else {
            p.setStockStatus(status);
            System.out.println("Stock status updated.");
        }
    }

     
    public K2636514_Product findProductById(String id) {
        for (K2636514_Product p : products) {
            if (p.getProductId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<K2636514_Product> getProductsByCategory(String category) {
        ArrayList<K2636514_Product> result = new ArrayList<>();
        for (K2636514_Product p : products) {
            if (p.getCategory().equals(category)) {
                result.add(p);
            }
        }
        return result;
    }

    public ArrayList<K2636514_Product> searchProducts(String keyword) {
        ArrayList<K2636514_Product> result = new ArrayList<>();
        for (K2636514_Product p : products) {
            boolean nameMatches = p.getProductName().toLowerCase().contains(keyword.toLowerCase());
            boolean idMatches = p.getProductId().equalsIgnoreCase(keyword);
            if (nameMatches || idMatches) {
                result.add(p);
            }
        }
        return result;
    }

     
     
    public boolean registerCustomer(String nic, String name, String contact, String address, String email) {
        if (nic.isEmpty() || name.isEmpty() || contact.isEmpty() || address.isEmpty() || email.isEmpty()) {
            System.out.println("Error: NIC, name, contact, address and email are all required.");
        } else if (nic.length() != 10 && nic.length() != 12) {
            System.out.println("Error: NIC must have 10 characters (old style) or 12 digits (new style).");
        } else if (!isValidContact(contact)) {
            System.out.println("Error: contact number must be exactly 10 digits.");
        } else if (!email.contains("@")) {
            System.out.println("Error: email address must contain @.");
        } else if (findCustomer(nic) != null) {
            System.out.println("Error: a customer with this NIC is already registered.");
        } else {
            customers.add(new K2636514_Customer(nic, name, contact, address, email));
            System.out.println("Registration successful.");
            return true;
        }
        return false;
    }

    public K2636514_Customer findCustomer(String nic) {
        for (K2636514_Customer c : customers) {
            if (c.getNic().equals(nic)) {
                return c;
            }
        }
        return null;
    }

    public void updateCustomer(K2636514_Customer customer, String address, String contact) {
        if (address.isEmpty()) {
            System.out.println("Error: delivery address cannot be empty.");
        } else if (!isValidContact(contact)) {
            System.out.println("Error: contact number must be exactly 10 digits.");
        } else {
            customer.setDeliveryAddress(address);
            customer.setContactNumber(contact);
            System.out.println("Account updated.");
        }
    }

     
    private boolean isValidContact(String contact) {
        if (contact.length() != 10) {
            return false;
        }
        for (int i = 0; i < contact.length(); i++) {
            if (!Character.isDigit(contact.charAt(i))) {
                return false;
            }
        }
        return true;
    }

     
    public void saveOrder(K2636514_Order order) {
        order.setOrderId(1001 + orders.size());       
         
        for (K2636514_OrderItem item : order.getItems()) {
            K2636514_Product p = item.getProduct();
            p.setQuantity(p.getQuantity() - item.getQuantity());
        }
        orders.add(order);
        order.notifyObservers("Order #" + order.getOrderId() + " has been placed.");
    }

    public K2636514_Order findOrder(int orderId) {
        for (K2636514_Order o : orders) {
            if (o.getOrderId() == orderId) {
                return o;
            }
        }
        return null;
    }

    public ArrayList<K2636514_Order> getOrdersForCustomer(K2636514_Customer customer) {
        ArrayList<K2636514_Order> result = new ArrayList<>();
        for (K2636514_Order o : orders) {
            if (o.getCustomer() == customer) {
                result.add(o);
            }
        }
        return result;
    }

    public ArrayList<K2636514_Order> getAllOrders() {
        return orders;
    }
}
