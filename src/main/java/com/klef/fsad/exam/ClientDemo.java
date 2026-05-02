package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT
        Transport t1 = new Transport(0, "Bus", new Date(), "Active", "Public");
        Transport t2 = new Transport(0, "Train", new Date(), "Inactive", "Rail");

        session.save(t1);
        session.save(t2);

        tx.commit();

        System.out.println("Inserted Successfully");

        // HQL QUERY
        Query<Transport> query = session.createQuery(
                "FROM Transport t WHERE t.id > :val", Transport.class);

        query.setParameter("val", 0);

        List<Transport> list = query.list();

        for (Transport t : list) 
        {
            System.out.println(t);
        }

        session.close();
        sf.close();
    }
}