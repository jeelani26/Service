package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert
        Service s = new Service(1,"Repair","10-03-2026","Pending");
        session.save(s);

        tx.commit();

        // Update using HQL
        tx = session.beginTransaction();

        Query q = session.createQuery("update Service set name=:n,status=:s where id=:i");
        q.setParameter("n","Maintenance");
        q.setParameter("s","Completed");
        q.setParameter("i",1);

        q.executeUpdate();

        tx.commit();

        session.close();
        sf.close();
    }
}