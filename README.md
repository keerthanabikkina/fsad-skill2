# HibernateInventory — Retail Inventory System (CRUD with Hibernate)

A complete Hibernate + JPA CRUD demo for a retail inventory system.

---

## Project Structure

```
HibernateInventory/
├── pom.xml                                       ← Maven config (Hibernate 5, MySQL 8)
├── src/main/
│   ├── java/com/inventory/
│   │   ├── entity/Product.java                  ← JPA Entity (@Entity, @Table, @Column)
│   │   ├── dao/ProductDAO.java                  ← All CRUD methods
│   │   ├── util/HibernateUtil.java              ← SessionFactory singleton
│   │   └── main/Main.java                       ← Demo runner
│   └── resources/
│       └── hibernate.cfg.xml                    ← DB connection + dialect settings
└── README.md
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 11+ |
| Maven | 3.6+ |
| MySQL | 8.0+ |
| Eclipse | 2023-06+ (Enterprise Java edition) |

---

## Setup Steps

### Step 1 — Create the MySQL database

Open MySQL Workbench or your terminal and run:

```sql
CREATE DATABASE inventory_db;
```

> Hibernate will create the `products` table automatically on first run
> (because `hbm2ddl.auto=update` is set in `hibernate.cfg.xml`).

### Step 2 — Update database credentials

Open `src/main/resources/hibernate.cfg.xml` and update:

```xml
<property name="hibernate.connection.username">YOUR_MYSQL_USERNAME</property>
<property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
```

Change the URL if your MySQL runs on a different port:

```xml
<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/inventory_db?useSSL=false&amp;serverTimezone=UTC
</property>
```

### Step 3 — Import into Eclipse

1. Open Eclipse → **File → Import → Existing Maven Projects**
2. Browse to the unzipped `HibernateInventory` folder
3. Select `pom.xml` → click **Finish**
4. Eclipse will download all Maven dependencies automatically
5. Right-click project → **Maven → Update Project** if needed

### Step 4 — Run the application

1. Open `src/main/java/com/inventory/main/Main.java`
2. Right-click → **Run As → Java Application**
3. Observe the console output for all CRUD operations

---

## ID Generation Strategies (Task 7)

Open `Product.java` — three strategies are shown, one active at a time.

| Strategy | Annotation | Behaviour |
|----------|-----------|-----------|
| **AUTO** *(default)* | `@GeneratedValue(strategy = GenerationType.AUTO)` | Hibernate chooses (uses a `hibernate_sequence` table with MySQL) |
| **IDENTITY** | `@GeneratedValue(strategy = GenerationType.IDENTITY)` | MySQL `AUTO_INCREMENT` — ID assigned after INSERT |
| **SEQUENCE** | `@GeneratedValue(strategy = GenerationType.SEQUENCE, ...)` | DB sequence object — allocationSize controls jump |

To switch strategy:
1. Comment out the active `@Id` block in `Product.java`
2. Uncomment the desired strategy block
3. Change `hbm2ddl.auto` to `create` in `hibernate.cfg.xml` (to reset the table)
4. Run — observe how the generated IDs differ

---

## CRUD Operations at a Glance

| Operation | DAO Method | Hibernate Call |
|-----------|-----------|---------------|
| Insert product | `addProduct(product)` | `session.save(product)` |
| Get by ID | `getProductById(id)` | `session.get(Product.class, id)` |
| Get all | `getAllProducts()` | HQL: `FROM Product` |
| Update price | `updatePrice(id, price)` | `session.update(product)` |
| Update quantity | `updateQuantity(id, qty)` | `session.update(product)` |
| Delete by ID | `deleteProduct(id)` | `session.delete(product)` |

---

## Expected Console Output (abbreviated)

```
============================================================
  HIBERNATE RETAIL INVENTORY SYSTEM
============================================================

------------------------------------------------------------
  1. INSERT — Adding Products
------------------------------------------------------------
Hibernate: insert into products (description, name, price, quantity) values (?, ?, ?, ?)
[DAO] Product ADDED successfully → Product [id=1 | name=Samsung Galaxy S24 ...]
...

------------------------------------------------------------
  2. SELECT — Retrieve Product by ID
------------------------------------------------------------
Hibernate: select product0_.product_id as ... from products product0_ where product0_.product_id=?
[DAO] Product FOUND → Product [id=1 | name=Samsung Galaxy S24 ...]

...

------------------------------------------------------------
  6. DELETE — Remove Discontinued Product
------------------------------------------------------------
Hibernate: delete from products where product_id=?
[DAO] Product DELETED → id=5
Confirmed: product id=5 no longer exists.
```

---

## GitHub Repository

Push your project with:

```bash
git init
git add .
git commit -m "Hibernate CRUD - Retail Inventory System"
git remote add origin https://github.com/YOUR_USERNAME/HibernateInventory.git
git push -u origin main
```
