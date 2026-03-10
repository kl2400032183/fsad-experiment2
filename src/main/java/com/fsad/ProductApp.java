package com.fsad;

import com.fsad.entity.Product;
import com.fsad.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductApp {

    public static void main(String[] args) {
        // Insert multiple products
        System.out.println("=== Inserting Products ===");
        insertProduct("Laptop", "High-performance laptop", 75000, 10);
        insertProduct("Mouse", "Wireless mouse", 500, 50);
        insertProduct("Keyboard", "Mechanical keyboard", 3000, 25);
        insertProduct("Monitor", "4K Monitor", 25000, 15);
        insertProduct("Headphones", "Noise-cancelling headphones", 5000, 30);

        // Retrieve product by id
        System.out.println("\n=== Retrieving Product by ID ===");
        retrieveProduct(1);

        // Update product price
        System.out.println("\n=== Updating Product Price ===");
        updateProductPrice(1, 72000);

        // Update product quantity
        System.out.println("\n=== Updating Product Quantity ===");
        updateProductQuantity(2, 45);

        // Delete product
        System.out.println("\n=== Deleting Product ===");
        deleteProduct(5);

        // Retrieve all products
        System.out.println("\n=== All Remaining Products ===");
        retrieveAllProducts();

        HibernateUtil.shutdown();
    }

    public static void insertProduct(String name, String description, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Product product = new Product(name, description, price, quantity);
            session.save(product);
            transaction.commit();
            System.out.println("Product inserted: " + product);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void retrieveProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Product product = session.get(Product.class, id);
            if (product != null) {
                System.out.println("Retrieved: " + product);
            } else {
                System.out.println("Product with ID " + id + " not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateProductPrice(int id, double newPrice) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setPrice(newPrice);
                session.update(product);
                transaction.commit();
                System.out.println("Product price updated: " + product);
            } else {
                System.out.println("Product with ID " + id + " not found");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateProductQuantity(int id, int newQuantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setQuantity(newQuantity);
                session.update(product);
                transaction.commit();
                System.out.println("Product quantity updated: " + product);
            } else {
                System.out.println("Product with ID " + id + " not found");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                session.delete(product);
                transaction.commit();
                System.out.println("Product deleted with ID: " + id);
            } else {
                System.out.println("Product with ID " + id + " not found");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void retrieveAllProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            var products = session.createQuery("FROM Product", Product.class).list();
            products.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
