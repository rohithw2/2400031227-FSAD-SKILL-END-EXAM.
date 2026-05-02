package com.klief.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Inventory.class)
                .buildSessionFactory();

        Session session = null;
        Transaction transaction = null;

        try {
            session = factory.openSession();
            transaction = session.beginTransaction();

            Inventory inventory = new Inventory("Laptop", "Dell XPS 15", new Date(), "Available");
            session.save(inventory);
            System.out.println("Inserted inventory with ID: " + inventory.getId());

            transaction.commit();

            transaction = session.beginTransaction();
            Inventory toDelete = session.get(Inventory.class, inventory.getId());
            if (toDelete != null) {
                session.delete(toDelete);
                System.out.println("Deleted inventory with ID: " + inventory.getId());
            }
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
            factory.close();
        }
    }
}
