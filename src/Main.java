
// Main.java
import com.project.InventoryManager;
import com.project.Product;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        manager.loadFromDB();  // load existing items
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Inventory Menu ====");
            System.out.println("1) Add product");
            System.out.println("2) View all products");
            System.out.println("3) View product by ID");
            System.out.println("4) Update product");
            System.out.println("5) Delete product");
            System.out.println("6) Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Product name: ");
                String name = sc.nextLine();
                System.out.print("Quantity: ");
                int qty = sc.nextInt();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                Product p = manager.addProduct(name, qty, price);
                if (p != null) {
                    System.out.println("Product added: " + p);
                } else {
                    System.out.println("Failed to add product.");
                }
            } else if (choice == 2) {
                System.out.println("Products in inventory:");
                for (Product p : manager.getAllProducts()) {
                    System.out.println(p);
                }
            } else if (choice == 3) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                Product p = manager.getProduct(id);
                if (p != null) {
                    System.out.println("Product: " + p);
                } else {
                    System.out.println("Product not found.");
                }
            } else if (choice == 4) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                System.out.print("New quantity: ");
                int qty = sc.nextInt();
                System.out.print("New price: ");
                double price = sc.nextDouble();
                sc.nextLine();
                boolean ok = manager.updateProduct(id, qty, price);
                if (ok) {
                    System.out.println("Update successful.");
                } else {
                    System.out.println("Update failed or product not found.");
                }
            } else if (choice == 5) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                boolean ok = manager.deleteProduct(id);
                if (ok) {
                    System.out.println("Product deleted.");
                } else {
                    System.out.println("Delete failed or product not found.");
                }
            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}