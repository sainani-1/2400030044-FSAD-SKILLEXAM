package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Transport t = new Transport(1,"Bus","2026-03-11","Running","Public");

        session.persist(t);

        tx.commit();

        Query<Transport> q = session.createQuery("from Transport", Transport.class);

        List<Transport> list = q.list();

        for(Transport tr : list)
        {
            System.out.println(tr.getId()+" "+tr.getName()+" "+tr.getDate()+" "+tr.getStatus()+" "+tr.getType());
        }

        session.close();
        sf.close();
    }
}