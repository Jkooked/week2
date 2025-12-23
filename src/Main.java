public class Main {
    public static void main(String[] args) {

        System.out.println("=== Grocery Store Management System ===\n");

        Product product1 = new Product(1, "Milk", 500, 10);
        Customer customer1 = new Customer(101, "Karima", "Regular", 8000);
        Sale sale1 = new Sale(1001, "Karima", 0, "2025-12-23");

        System.out.println("--- INITIAL DATA ---");
        System.out.println(product1);
        System.out.println(customer1);
        System.out.println(sale1);

        System.out.println("\n--- PRODUCT METHODS ---");
        System.out.println("Is product in stock? " + product1.isInStock());
        product1.restock(5);
        System.out.println("After restock: " + product1);

        System.out.println("\n--- CUSTOMER METHODS ---");
        customer1.addPurchase(3000);
        System.out.println("Total purchases: " + customer1.getTotalPurchases());
        System.out.println("Is VIP: " + customer1.isVIP());

        System.out.println("\n--- SALE METHODS ---");
        sale1.addItem(product1.getPrice());
        sale1.addItem(product1.getPrice());
        System.out.println("Sale total: " + sale1.calculateTotal());

        System.out.println("\n--- FINAL DATA ---");
        System.out.println(product1);
        System.out.println(customer1);
        System.out.println(sale1);

        System.out.println("\n=== Program Complete ===");
    }
}
