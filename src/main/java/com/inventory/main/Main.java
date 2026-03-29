package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.List;

/**
 * Main — Entry point for the Hibernate Retail Inventory System.
 *
 * Demonstrates all CRUD operations:
 *   1. INSERT  — add multiple products
 *   2. SELECT  — retrieve a product by id
 *   3. SELECT  — retrieve all products
 *   4. UPDATE  — change price
 *   5. UPDATE  — change quantity
 *   6. DELETE  — remove a discontinued product
 */
public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        printBanner("HIBERNATE RETAIL INVENTORY SYSTEM");

        // ─────────────────────────────────────────────────────────
        // 1. CREATE — Insert multiple products
        // ─────────────────────────────────────────────────────────
        printSection("1. INSERT — Adding Products");

        Product p1 = new Product("Samsung Galaxy S24",
                "6.2-inch FHD+ AMOLED, 256GB, Snapdragon 8 Gen 3",
                79999.00, 50);

        Product p2 = new Product("Apple iPhone 15",
                "6.1-inch Super Retina XDR, A16 Bionic, 128GB",
                74999.00, 30);

        Product p3 = new Product("Sony WH-1000XM5",
                "Wireless ANC Headphones, 30hr battery, Multipoint",
                24999.00, 75);

        Product p4 = new Product("Logitech MX Master 3S",
                "Ergonomic Wireless Mouse, 8K DPI, Quiet Clicks",
                7999.00, 120);

        Product p5 = new Product("Discontinued Webcam 720p",
                "Legacy model — no longer in production",
                999.00, 0);

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);
        dao.addProduct(p4);
        dao.addProduct(p5);   // This one will be deleted later

        // ─────────────────────────────────────────────────────────
        // 2. READ — Retrieve a product by id
        // ─────────────────────────────────────────────────────────
        printSection("2. SELECT — Retrieve Product by ID");

        Product fetched = dao.getProductById(p1.getId());
        if (fetched != null) {
            System.out.println("Fetched → " + fetched);
        }

        // ─────────────────────────────────────────────────────────
        // 3. READ — Retrieve all products
        // ─────────────────────────────────────────────────────────
        printSection("3. SELECT ALL — All Products in Inventory");

        List<Product> allProducts = dao.getAllProducts();
        allProducts.forEach(System.out::println);

        // ─────────────────────────────────────────────────────────
        // 4. UPDATE — Change price of Samsung Galaxy S24
        // ─────────────────────────────────────────────────────────
        printSection("4. UPDATE PRICE — Samsung Galaxy S24");

        System.out.println("Before → " + dao.getProductById(p1.getId()));
        dao.updatePrice(p1.getId(), 72999.00);
        System.out.println("After  → " + dao.getProductById(p1.getId()));

        // ─────────────────────────────────────────────────────────
        // 5. UPDATE — Change quantity of Apple iPhone 15
        // ─────────────────────────────────────────────────────────
        printSection("5. UPDATE QUANTITY — Apple iPhone 15");

        System.out.println("Before → " + dao.getProductById(p2.getId()));
        dao.updateQuantity(p2.getId(), 55);
        System.out.println("After  → " + dao.getProductById(p2.getId()));

        // ─────────────────────────────────────────────────────────
        // 6. DELETE — Remove the discontinued webcam
        // ─────────────────────────────────────────────────────────
        printSection("6. DELETE — Remove Discontinued Product");

        System.out.println("Deleting product id = " + p5.getId());
        dao.deleteProduct(p5.getId());

        // Confirm deletion
        Product shouldBeNull = dao.getProductById(p5.getId());
        if (shouldBeNull == null) {
            System.out.println("Confirmed: product id=" + p5.getId() + " no longer exists.");
        }

        // ─────────────────────────────────────────────────────────
        // 7. Final state — all remaining products
        // ─────────────────────────────────────────────────────────
        printSection("7. FINAL INVENTORY STATE");

        List<Product> finalList = dao.getAllProducts();
        finalList.forEach(System.out::println);

        // ─────────────────────────────────────────────────────────
        // Cleanup
        // ─────────────────────────────────────────────────────────
        HibernateUtil.shutdown();
        System.out.println("\n[Main] Application finished successfully.");
    }

    // ─────────────────────────────────────────────────────────────
    // Utility helpers for console formatting
    // ─────────────────────────────────────────────────────────────

    private static void printBanner(String title) {
        String line = "=".repeat(60);
        System.out.println("\n" + line);
        System.out.println("  " + title);
        System.out.println(line + "\n");
    }

    private static void printSection(String heading) {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("  " + heading);
        System.out.println("-".repeat(60));
    }
}
