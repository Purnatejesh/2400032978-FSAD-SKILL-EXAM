package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Department d = new Department("CSE","Computer Science",new Date(),"Active");
        session.save(d);
        System.out.println("Inserted");

        Department dep = session.get(Department.class,1);
        if(dep!=null)
        {
            session.delete(dep);
            System.out.println("Deleted");
        }

        tx.commit();
        session.close();
        sf.close();
    }
}