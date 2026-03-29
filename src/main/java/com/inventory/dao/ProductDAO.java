package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * ProductDAO — Data Access Object for the Product entity.
 *
 * Provides all CRUD operations:
 *   C  — addProduct()           INSERT
 *   R  — getProductById()       SELECT by PK
 *      — getAllProducts()        SELECT all
 *   U  — updatePrice()          UPDATE price column
 *      — updateQuantity()        UPDATE quantity column
 *   D  — deleteProduct()        DELETE by PK
 */
public class ProductDAO {

    // ─────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────

    /**
     * Inserts a new Product record into the database.
     *
     * @param product the Product object to persist (id will be assigned by DB)
     */
    public void addProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            session.save(product);          // generates INSERT statement

            tx.commit();
            System.out.println("[DAO] Product ADDED successfully → " + product);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[DAO] addProduct FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────────────────────────

    /**
     * Retrieves a Product by its primary key.
     *
     * @param id the product_id to look up
     * @return the Product object, or null if not found
     */
    public Product getProductById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Product product = session.get(Product.class, id);  // SELECT by PK

            if (product != null) {
                System.out.println("[DAO] Product FOUND → " + product);
            } else {
                System.out.println("[DAO] No product found with id = " + id);
            }
            return product;

        } catch (Exception e) {
            System.err.println("[DAO] getProductById FAILED: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Retrieves all products from the database.
     *
     * @return a List of all Product records (empty list if none exist)
     */
    @SuppressWarnings("unchecked")
    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // HQL (Hibernate Query Language) — entity name, not table name
            List<Product> products = session.createQuery("FROM Product ORDER BY id").list();

            System.out.println("[DAO] Total products retrieved: " + products.size());
            return products;

        } catch (Exception e) {
            System.err.println("[DAO] getAllProducts FAILED: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    // ─────────────────────────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────────────────────────

    /**
     * Updates the price of an existing product.
     *
     * @param id       the product_id to update
     * @param newPrice the new price value
     */
    public void updatePrice(Long id, double newPrice) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setPrice(newPrice);
                session.update(product);    // generates UPDATE statement
                tx.commit();
                System.out.println("[DAO] Price UPDATED → " + product);
            } else {
                tx.rollback();
                System.out.println("[DAO] updatePrice — product id " + id + " not found.");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[DAO] updatePrice FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Updates the quantity of an existing product.
     *
     * @param id          the product_id to update
     * @param newQuantity the new quantity value
     */
    public void updateQuantity(Long id, int newQuantity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setQuantity(newQuantity);
                session.update(product);    // generates UPDATE statement
                tx.commit();
                System.out.println("[DAO] Quantity UPDATED → " + product);
            } else {
                tx.rollback();
                System.out.println("[DAO] updateQuantity — product id " + id + " not found.");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[DAO] updateQuantity FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────────────────────

    /**
     * Deletes a discontinued product from the database by its id.
     *
     * @param id the product_id to remove
     */
    public void deleteProduct(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                session.delete(product);    // generates DELETE statement
                tx.commit();
                System.out.println("[DAO] Product DELETED → id=" + id);
            } else {
                tx.rollback();
                System.out.println("[DAO] deleteProduct — product id " + id + " not found.");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[DAO] deleteProduct FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
