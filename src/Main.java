import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Product> products = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Test data
        products.add(new Product(1, "Milk", 500, 10));
        products.add(new Product(2, "Bread", 150, 20));

        customers.add(new Customer(101, "Karima", "Regular", 8000));
        customers.add(new Customer(102, "Aidar", "Gold", 12000));

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewAllProducts();
                case 3 -> addCustomer();
                case 4 -> viewAllCustomers();
                case 0 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice!");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== GROCERY STORE SYSTEM ===");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Add Customer");
        System.out.println("4. View All Customers");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addProduct() {
        System.out.print("Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        System.out.print("Stock quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();

        products.add(new Product(id, name, price, qty));
        System.out.println("Product added!");
    }

    private static void viewAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void addCustomer() {
        System.out.print("Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Membership level: ");
        String level = scanner.nextLine();

        System.out.print("Total purchases: ");
        double total = scanner.nextDouble();
        scanner.nextLine();

        customers.add(new Customer(id, name, level, total));
        System.out.println("Customer added!");
    }

    private static void viewAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer c : customers) {
            System.out.println(c);
        }
    }
}
