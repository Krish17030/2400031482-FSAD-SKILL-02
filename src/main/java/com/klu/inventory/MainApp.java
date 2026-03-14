
package com.klu.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop","Gaming Laptop",75000,10);
        Product p2 = new Product("Mouse","Wireless Mouse",800,50);

        session.persist(p1);
        session.persist(p2);

        tx.commit();

        // READ
        Product product = session.get(Product.class,1);
        System.out.println("Product Name: "+product.getName());

        // UPDATE
        session.beginTransaction();
        product.setPrice(70000);
        session.merge(product);
        session.getTransaction().commit();

        // DELETE
        session.beginTransaction();
        Product deleteProduct = session.get(Product.class,2);
        session.remove(deleteProduct);
        session.getTransaction().commit();

        session.close();

        System.out.println("CRUD operations executed successfully");
    }
}
