public class Main {
    public static void main(String[] args) {

        System.out.println("=== Grocery Store Management System ===\n");

        // Создание объектов
        Product product1 = new Product(1, "Milk", 500, 10);
        Customer customer1 = new Customer(101, "Alice", "Regular", 8000);
        Sale sale1 = new Sale(1001, "Alice", 0, "2025-09-21");

        // Печать начального состояния
        System.out.println("--- INITIAL DATA ---");
        System.out.println(product1);
        System.out.println(customer1);
        System.out.println(sale1);

        // Проверка методов Product
        System.out.println("\n--- PRODUCT METHODS ---");
        System.out.println("Is product in stock? " + product1.isInStock());
        product1.restock(5);
        System.out.println("After restock: " + product1);

        // Проверка методов Customer
        System.out.println("\n--- CUSTOMER METHODS ---");
        customer1.addPurchase(3000);
        System.out.println("Total purchases: " + customer1.getTotalPurchases());
        System.out.println("Is VIP: " + customer1.isVIP());

        // Проверка методов Sale
        System.out.println("\n--- SALE METHODS ---");
        sale1.addItem(product1.getPrice());
        sale1.addItem(product1.getPrice());
        System.out.println("Sale total: " + sale1.calculateTotal());

        // Итог
        System.out.println("\n--- FINAL DATA ---");
        System.out.println(product1);
        System.out.println(customer1);
        System.out.println(sale1);

        System.out.println("\n=== Program Complete ===");
    }
}
