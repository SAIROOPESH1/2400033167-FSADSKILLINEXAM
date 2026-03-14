package com.klu;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Shipments.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // inserting data
        Shipments s1 = new Shipments(1,"Amazon Order","2026-03-12","Shipped");
        Shipments s2 = new Shipments(2,"Flipkart Package","2026-03-13","Delivered");

        session.save(s1);
        session.save(s2);

        tx.commit();

        System.out.println("Data Inserted Successfully");

        session.close();
        factory.close();
    }
}