package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
       Configuration cg = new Configuration();
       cg.configure("hibernate.cfg.xml");
       SessionFactory factory = cg.buildSessionFactory();
       Session ss=factory.openSession();
       Transaction transaction = ss.beginTransaction();
       Student s1 = new Student();
       s1.setId(1);
       s1.setName("Bubai");
       s1.setRoll(27);
       ss.save(s1);
       System.out.println("insert successfully");
       transaction.commit();
       
    }
}
