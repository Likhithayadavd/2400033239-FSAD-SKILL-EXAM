package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Ticket t1 = new Ticket("Login Issue", "Open", new Date(), "High");
        Ticket t2 = new Ticket("Payment Error", "Open", new Date(), "Medium");

        session.save(t1);
        session.save(t2);

        tx.commit();
        System.out.println("Records Inserted");

        // UPDATE USING HQL
        session.beginTransaction();

        String hql = "update Ticket set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);
        query.setParameter(1, "Updated Ticket");
        query.setParameter(2, "Closed");
        query.setParameter(3, 1);

        int result = query.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Rows Updated : " + result);

        session.close();
        sf.close();
    }
}