package com.inventory.entity;

import javax.persistence.*;

/**
 * Product Entity — maps to the "products" table in the database.
 *
 * ─────────────────────────────────────────────────────────────────
 * ID GENERATION STRATEGIES (Task 7)
 * ─────────────────────────────────────────────────────────────────
 * Three strategies are shown below. Only ONE @Id block should be
 * active at a time. Uncomment the one you want to test and comment
 * out the other two.
 *
 * STRATEGY 1 — AUTO (default, lets Hibernate decide)
 *   Hibernate picks the best strategy for the configured dialect.
 *   With MySQL it usually falls back to a hibernate_sequence table.
 *   IDs: 1, 2, 3 …
 *
 * STRATEGY 2 — IDENTITY (MySQL AUTO_INCREMENT)
 *   The database column is AUTO_INCREMENT.
 *   IDs are assigned after INSERT, so Hibernate must do a round-trip.
 *   IDs: 1, 2, 3 …  (but gaps can appear after rollbacks)
 *
 * STRATEGY 3 — SEQUENCE (database sequence object)
 *   Hibernate pre-allocates a block of IDs from a DB sequence.
 *   With MySQL 8 this requires explicit sequence support (or a
 *   table-based workaround). Values jump by allocationSize (50 by default).
 *   IDs: 1, 51, 101 …  (because allocationSize=50)
 * ─────────────────────────────────────────────────────────────────
 */
@Entity
@Table(name = "products")
public class Product {

    // ─── STRATEGY 1: AUTO (currently active) ─────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "product_id")
    private Long id;

    // ─── STRATEGY 2: IDENTITY ─────────────────────────────────────
    // Uncomment the block below and comment out Strategy 1 to use IDENTITY:
    /*
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;
    */

    // ─── STRATEGY 3: SEQUENCE ─────────────────────────────────────
    // Uncomment the block below and comment out Strategy 1 to use SEQUENCE:
    /*
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
        name       = "product_seq",
        sequenceName = "product_sequence",
        allocationSize = 1          // set to 1 so IDs are 1,2,3 (no gaps)
    )
    @Column(name = "product_id")
    private Long id;
    */

    // ──────────────────────────────────────────────────────────────
    // Regular columns
    // ──────────────────────────────────────────────────────────────

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    // ──────────────────────────────────────────────────────────────
    // Constructors
    // ──────────────────────────────────────────────────────────────

    /** Default (no-arg) constructor — required by Hibernate. */
    public Product() {}

    /** Convenience constructor for creating new products. */
    public Product(String name, String description, double price, int quantity) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.quantity    = quantity;
    }

    // ──────────────────────────────────────────────────────────────
    // Getters & Setters
    // ──────────────────────────────────────────────────────────────

    public Long getId()                { return id; }
    public void setId(Long id)         { this.id = id; }

    public String getName()            { return name; }
    public void setName(String name)   { this.name = name; }

    public String getDescription()             { return description; }
    public void setDescription(String desc)    { this.description = desc; }

    public double getPrice()           { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity()               { return quantity; }
    public void setQuantity(int quantity)  { this.quantity = quantity; }

    // ──────────────────────────────────────────────────────────────
    // toString
    // ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "Product [id=%d | name=%-25s | price=%8.2f | qty=%4d | desc=%s]",
            id, name, price, quantity, description
        );
    }
}
