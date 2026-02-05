/*
Kreirati novi Java projekt koji će sadržavati perzistentnu klasu „Product” s varijablama „id” (Long), „name” (String) i
„price” (BigDecimal) te odgovarajuću konfiguraciju u datoteci „hibernate.cfg.xml”.
Kreirati novu klasu s „main” metodom koja će učitavati konfiguraciju te pozivati metode „addProduct”, „updateProduct” i „deleteProduct”,
ali uz korištenje Hibernate sesije i transakcija.
Svaka metoda mora na početku pokrenuti transakciju, obaviti operaciju s bazom podataka (spremanje, ažuriranje ili brisanje),
obaviti „commit” ili „rollback” (u slučaju pogreške) te zatvoriti Hibernate sesiju.

Primjer implementacije metode "addProduct" može izgledati ovako:

*/

package org.example;

import org.example.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.math.BigDecimal;

public class Main {
    private static final SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    public static void main(String[] args) {


        // Otvaranje sesije
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        Product product1 = new Product("Lopta", new BigDecimal("35.21"));

        addProduct(product1);
        System.out.println("Product added: " + product1.getName() + "Id: " + product1.getId());

        product1.setName("Avion");
        product1.setPrice(new BigDecimal("50.00"));
        updateProduct(product1);
        System.out.println("Product updated: " + product1);

        deleteProduct(product1);
        System.out.println("Deleted product: " + product1);

        sessionFactory.close();

    }

    public static void addProduct(Product product) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(product);
            transaction.commit();
            System.out.println("Product added successfully!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }



    public static void updateProduct(Product product) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Product upProduct = session.get(Product.class, product.getId());
            if (upProduct != null) {

                upProduct.setName(product.getName());
                upProduct.setPrice(product.getPrice());

                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product with ID " + product.getId() + " not found!");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Transaction rolled back due to error!");
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }


    public static void deleteProduct(Product product) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();


            Product productToDelete = session.get(Product.class, product.getId());
            if (productToDelete != null) {
                session.remove(productToDelete);
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product with ID " + product.getId() + " not found!");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Transaction rolled back due to error!");
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }


}
