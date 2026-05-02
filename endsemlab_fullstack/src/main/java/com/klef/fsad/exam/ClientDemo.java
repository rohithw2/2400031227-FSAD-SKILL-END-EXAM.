package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Inventory inv1 = new Inventory("Laptop", "Dell XPS 15", new Date(), "Available");
            Inventory inv2 = new Inventory("Mouse", "Logitech G502", new Date(), "Available");

            session.persist(inv1);
            session.persist(inv2);
            System.out.println("Inserted records successfully.");

            tx.commit();

            tx = session.beginTransaction();
            Inventory toDelete = session.get(Inventory.class, 1);
            if (toDelete != null) {
                session.remove(toDelete);
                System.out.println("Deleted record with ID: 1");
            }
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}
