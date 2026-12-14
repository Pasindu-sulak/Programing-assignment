import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

 
public class K2636514_FreshMartApp {
    private static Scanner scanner = new Scanner(System.in);
    private static K2636514_FreshMartSystem system = new K2636514_FreshMartSystem();

    private static String[] CATEGORIES = {"Vegetables", "Fruits", "Dairy", "Household Essentials"};
    private static String[] STATUSES = {"In Stock", "Low Stock", "Out of Stock"};
    private static String[] TIME_SLOTS = {"9AM-12PM", "12PM-3PM", "3PM-6PM"};

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== FRESHMART GROCERY DELIVERY SYSTEM =====");
            System.out.println("1. Administrator");
            System.out.println("2. Customer");
            System.out.println("0. Exit");
            int choice = readInt("Choose: ");
            if (choice == 1) {
                adminMenu();
            } else if (choice == 2) {
                customerMenu();
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

     
    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

     
    private static int readInt(String prompt) {
        try {
            return Integer.parseInt(readText(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

     
    private static double readDouble(String prompt) {
        try {
            return Double.parseDouble(readText(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

     
    private static String chooseFrom(String[] options, String prompt) {
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        int n = readInt(prompt);
        if (n < 1 || n > options.length) {
            System.out.println("Invalid choice.");
            return null;
        }
        return options[n - 1];
    }

    private static void printProducts(ArrayList<K2636514_Product> list) {
        if (list.isEmpty()) {
            System.out.println("No products found.");
        }
        for (K2636514_Product p : list) {
            System.out.println(p);
        }
    }

     
    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMINISTRATOR MENU ---");
            System.out.println("1. Add product");
            System.out.println("2. Update product (name / price)");
            System.out.println("3. Remove product");
            System.out.println("4. Update stock quantity");
            System.out.println("5. Update stock status");
            System.out.println("6. View inventory by category");
            System.out.println("7. Update order status (move to next step)");
            System.out.println("0. Back");
            int choice = readInt("Choose: ");

            if (choice == 1) {
                String id = readText("Product ID: ");
                String name = readText("Product name: ");
                String category = chooseFrom(CATEGORIES, "Choose category: ");
                if (category != null) {
                    double price = readDouble("Unit price: ");
                    int quantity = readInt("Stock quantity: ");
                    system.addProduct(id, name, category, price, quantity);
                }
            } else if (choice == 2) {
                String id = readText("Product ID to update: ");
                String name = readText("New name: ");
                double price = readDouble("New unit price: ");
                system.updateProduct(id, name, price);
            } else if (choice == 3) {
                system.removeProduct(readText("Product ID to remove: "));
            } else if (choice == 4) {
                String id = readText("Product ID: ");
                int quantity = readInt("New stock quantity: ");
                system.updateStockQuantity(id, quantity);
            } else if (choice == 5) {
                String id = readText("Product ID: ");
                String status = chooseFrom(STATUSES, "Choose status: ");
                if (status != null) {
                    system.updateStockStatus(id, status);
                }
            } else if (choice == 6) {
                String category = chooseFrom(CATEGORIES, "Choose category: ");
                if (category != null) {
                    printProducts(system.getProductsByCategory(category));
                }
            } else if (choice == 7) {
                updateOrderStatus();
            } else if (choice == 0) {
                back = true;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void updateOrderStatus() {
        if (system.getAllOrders().isEmpty()) {
            System.out.println("There are no orders yet.");
            return;
        }
        for (K2636514_Order o : system.getAllOrders()) {
            System.out.println("Order #" + o.getOrderId() + " - " + o.getCustomer().getFullName()
                    + " - " + o.getStatusName());
        }
        K2636514_Order order = system.findOrder(readInt("Order number: "));
        if (order == null) {
            System.out.println("Order not found.");
        } else {
            order.moveToNextState();      
        }
    }

     
    private static void customerMenu() {
        System.out.println("\n1. Register new account");
        System.out.println("2. Log in with NIC");
        int choice = readInt("Choose: ");
        K2636514_Customer customer = null;

        if (choice == 1) {
            String nic = readText("NIC: ");
            String name = readText("Full name: ");
            String contact = readText("Contact number: ");
            String address = readText("Delivery address: ");
            String email = readText("Email address: ");
            if (system.registerCustomer(nic, name, contact, address, email)) {
                customer = system.findCustomer(nic);
            }
        } else if (choice == 2) {
            customer = system.findCustomer(readText("NIC: "));
            if (customer == null) {
                System.out.println("No account found for that NIC.");
            }
        } else {
            System.out.println("Invalid choice.");
        }

        if (customer == null) return;

        boolean back = false;
        while (!back) {
            System.out.println("\n--- CUSTOMER MENU (" + customer.getFullName() + ") ---");
            System.out.println("1. Browse products by category");
            System.out.println("2. Search products (name or ID)");
            System.out.println("3. Place delivery order");
            System.out.println("4. View order history");
            System.out.println("5. Cancel an order");
            System.out.println("6. Update my account details");
            System.out.println("0. Back");
            int c = readInt("Choose: ");

            if (c == 1) {
                String category = chooseFrom(CATEGORIES, "Choose category: ");
                if (category != null) {
                    printProducts(system.getProductsByCategory(category));
                }
            } else if (c == 2) {
                printProducts(system.searchProducts(readText("Enter product name or ID: ")));
            } else if (c == 3) {
                placeOrder(customer);
            } else if (c == 4) {
                orderHistory(customer);
            } else if (c == 5) {
                cancelOrder(customer);
            } else if (c == 6) {
                String address = readText("New delivery address: ");
                String contact = readText("New contact number: ");
                system.updateCustomer(customer, address, contact);
            } else if (c == 0) {
                back = true;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void placeOrder(K2636514_Customer customer) {
         
        K2636514_OrderBuilder builder = new K2636514_OrderBuilder();
        builder.setCustomer(customer);

        System.out.println("Add products to your order. Press Enter on an empty Product ID when finished.");
        while (true) {
            String id = readText("Product ID: ");
            if (id.isEmpty()) break;
            K2636514_Product product = system.findProductById(id);
            if (product == null) {
                System.out.println("Product not found.");
            } else {
                int quantity = readInt("Quantity: ");
                builder.addItem(product, quantity);
            }
        }

         
        int days = readInt("Delivery date - days from today (1 = tomorrow, 2 = day after, ...): ");
        LocalDate deliveryDate = LocalDate.now().plusDays(days);
        System.out.println("Delivery date: " + deliveryDate);
        builder.setDeliveryDate(deliveryDate);

        String slot = chooseFrom(TIME_SLOTS, "Choose time slot: ");
        builder.setTimeSlot(slot);

        K2636514_Order order = builder.build();       
        if (order != null) {
            system.saveOrder(order);
            order.printInvoice();
        }
    }

    private static void orderHistory(K2636514_Customer customer) {
        ArrayList<K2636514_Order> list = system.getOrdersForCustomer(customer);
        if (list.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        for (K2636514_Order o : list) {
            System.out.printf("Order #%d | %s %s | %s | LKR %.2f%n", o.getOrderId(),
                    o.getDeliveryDate(), o.getTimeSlot(), o.getStatusName(), o.getFinalAmount());
        }
        int id = readInt("Enter an order number to view its invoice (or 0 to skip): ");
        K2636514_Order order = system.findOrder(id);
        if (order != null && order.getCustomer() == customer) {
            order.printInvoice();
        }
    }

    private static void cancelOrder(K2636514_Customer customer) {
        K2636514_Order order = system.findOrder(readInt("Order number to cancel: "));
        if (order == null || order.getCustomer() != customer) {
            System.out.println("Order not found on your account.");
        } else {
            order.cancelOrder();      
        }
    }
}
