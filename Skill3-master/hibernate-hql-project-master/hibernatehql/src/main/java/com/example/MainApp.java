package com.example;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        // 1️⃣ Sorting by Price Ascending
        System.out.println("=== Price Ascending ===");
        Query<Product> sortAsc = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        for (Product p : sortAsc.list()) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // 2️⃣ Sorting by Price Descending
        System.out.println("\n=== Price Descending ===");
        Query<Product> sortDesc = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class);

        for (Product p : sortDesc.list()) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // 3️⃣ Sort by Quantity (Highest First)
        System.out.println("\n=== Quantity Descending ===");
        Query<Product> sortQty = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class);

        for (Product p : sortQty.list()) {
            System.out.println(p.getName() + " - " + p.getQuantity());
        }

        // 4️⃣ Pagination (First 3)
        System.out.println("\n=== First 3 Products ===");
        Query<Product> pagination = session.createQuery(
                "FROM Product", Product.class);

        pagination.setFirstResult(0);
        pagination.setMaxResults(3);

        for (Product p : pagination.list()) {
            System.out.println(p.getName());
        }

        // 5️⃣ Total Count
        Query<Long> totalCount = session.createQuery(
                "SELECT COUNT(*) FROM Product", Long.class);

        System.out.println("\nTotal Products: " + totalCount.uniqueResult());

        // 6️⃣ Count where quantity > 0
        Query<Long> availableCount = session.createQuery(
                "SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class);

        System.out.println("Available Products: " + availableCount.uniqueResult());

        // 7️⃣ Min & Max Price
        Query<Object[]> minMax = session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product");

        Object[] result = minMax.uniqueResult();

        System.out.println("Min Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);

        // 8️⃣ GROUP BY Description
        System.out.println("\n=== Group By Description ===");
        Query<Object[]> groupBy = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description");

        for (Object[] row : groupBy.list()) {
            System.out.println(row[0] + " - " + row[1]);
        }

        // 9️⃣ Price Range Filter
        System.out.println("\n=== Products Between 100 and 2000 ===");
        Query<Product> range = session.createQuery(
                "FROM Product WHERE price BETWEEN 100 AND 2000", Product.class);

        for (Product p : range.list()) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // 🔟 LIKE Queries
        System.out.println("\n=== Names Starting with P ===");
        Query<Product> likeStart = session.createQuery(
                "FROM Product WHERE name LIKE 'P%'", Product.class);

        for (Product p : likeStart.list()) {
            System.out.println(p.getName());
        }

        session.close();
        factory.close();
    }
}