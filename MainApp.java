package restaurant;

import model.*;
import service.*;

import java.util.Scanner;
public class MainApp {
	    private static final Scanner sc = new Scanner(System.in);
	    private static final MenuService menuService = new MenuService();
	    private static final CustomerService customerService = new CustomerService();
	    private static final OrderService orderService = new OrderService(customerService);

	    public static void main(String[] args) {

	        System.out.println("=================================");
	        System.out.println("  RESTAURANT MANAGEMENT SYSTEM");
	        System.out.println("=================================");

	        while (true) {
	            System.out.println("\n--- Main Menu ---");
	            System.out.println("1. Menu Management");
	            System.out.println("2. Customer Management");
	            System.out.println("3. Order Management");
	            System.out.println("4. Exit");

	            int choice = readInt("Choose option: ");

	            switch (choice) {
	                case 1 -> menuManagement();
	                case 2 -> customerManagement();
	                case 3 -> orderManagement();
	                case 4 -> {
	                    System.out.println("👋 Exiting application...");
	                    System.exit(0);
	                }
	                default -> System.out.println("❌ Invalid main menu option");
	            }
	        }
	    }

	    // ================= MENU MANAGEMENT =================
	    private static void menuManagement() {
	        System.out.println("\n--- Menu Management ---");
	        System.out.println("1. Add Menu Item");
	        System.out.println("2. View Menu Items");
	        System.out.println("3. Back");

	        int choice = readInt("Choose option: ");

	        switch (choice) {
	            case 1 -> addMenuItem();
	            case 2 -> menuService.view();
	            case 3 -> { return; }
	            default -> System.out.println("❌ Invalid option");
	        }
	    }

	    private static void addMenuItem() {
	        int menuId = readPositiveInt("Menu ID: ");
	        String menuName = readNonEmptyString("Item Name: ");
	        double price = readPositiveDouble("Price: ");

	        System.out.println("""
	                Choose Category:
	                1. Starter
	                2. Main Course
	                3. Dessert
	                4. Beverage
	                """);

	        String category;
	        while (true) {
	            int catChoice = readInt("Enter category option (1-4): ");
	            switch (catChoice) {
	                case 1 -> category = "Starter";
	                case 2 -> category = "Main Course";
	                case 3 -> category = "Dessert";
	                case 4 -> category = "Beverage";
	                default -> {
	                    System.out.println("❌ Invalid category. Try again.");
	                    continue;
	                }
	            }
	            break;
	        }

	        MenuItem item = new MenuItem(menuId, menuName, price, category);
	        menuService.add(item);

	        System.out.println("✔ Stored Menu Item:");
	        System.out.println(item);
	    }

	    // ================= CUSTOMER MANAGEMENT =================
	    private static void customerManagement() {
	        System.out.println("\n--- Customer Management ---");
	        System.out.println("1. Add Customer");
	        System.out.println("2. View Customers");
	        System.out.println("3. Back");

	        int choice = readInt("Choose option: ");

	        switch (choice) {
	            case 1 -> addCustomer();
	            case 2 -> customerService.view();
	            case 3 -> { return; }
	            default -> System.out.println("❌ Invalid option");
	        }
	    }

	    private static void addCustomer() {
	        int customerId = readPositiveInt("Customer ID: ");
	        String customerName = readNonEmptyString("Customer Name: ");
	        String phone = readPhone("Phone Number: ");

	        Customer customer = new Customer(customerId, customerName, phone);
	        customerService.add(customer);

	        System.out.println("✔ Stored Customer:");
	        System.out.println(customer);
	    }

	    // ================= ORDER MANAGEMENT =================
	    private static void orderManagement() {
	        System.out.println("\n--- Order Management ---");
	        System.out.println("1. Create Order");
	        System.out.println("2. Add Item to Order (Coming soon)");
	        System.out.println("3. View Orders");
	        System.out.println("4. Back");

	        int choice = readInt("Choose option: ");

	        switch (choice) {
	            case 1 -> {
	                int orderId = readPositiveInt("Order ID: ");
	                int customerId = readPositiveInt("Customer ID: ");

	                try {
	                    Order order = orderService.create(orderId, customerId);
	                    System.out.println("✔ Stored Order:");
	                    System.out.println(order);
	                } catch (RuntimeException e) {
	                    System.out.println("❌ " + e.getMessage());
	                }
	            }
	            case 2 -> System.out.println("⚠ Feature coming soon");
	            case 3 -> orderService.view();
	            case 4 -> { return; }
	            default -> System.out.println("❌ Invalid option");
	        }
	    }

	    // ================= INPUT HELPERS =================
	    private static int readInt(String msg) {
	        while (true) {
	            try {
	                System.out.print(msg);
	                return Integer.parseInt(sc.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("❌ Enter numbers only");
	            }
	        }
	    }

	    private static int readPositiveInt(String msg) {
	        while (true) {
	            int val = readInt(msg);
	            if (val <= 0) System.out.println("❌ Value must be positive");
	            else return val;
	        }
	    }

	    private static double readDouble(String msg) {
	        while (true) {
	            try {
	                System.out.print(msg);
	                return Double.parseDouble(sc.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("❌ Enter valid number");
	            }
	        }
	    }

	    private static double readPositiveDouble(String msg) {
	        while (true) {
	            double val = readDouble(msg);
	            if (val <= 0) System.out.println("❌ Value must be greater than 0");
	            else return val;
	        }
	    }

	    private static String readString(String msg) {
	        System.out.print(msg);
	        return sc.nextLine();
	    }

	    private static String readNonEmptyString(String msg) {
	        while (true) {
	            String val = readString(msg).trim();
	            if (val.isEmpty()) System.out.println("❌ Input cannot be empty");
	            else if (val.matches("\\d+")) System.out.println("❌ Input cannot be a number");
	            else return val;
	        }
	    }

	    private static String readPhone(String msg) {
	        while (true) {
	            String val = readString(msg).trim();
	            if (!val.matches("\\d{10}")) System.out.println("❌ Enter a valid 10-digit phone number");
	            else return val;
	        }
	    }

	}


