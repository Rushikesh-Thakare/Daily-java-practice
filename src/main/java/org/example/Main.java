package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        students s1 = new students();
        students s2 = new students();
        s2.setName("Tanu");
        s2.setAge(18);
        s1.setName("Rushikesh");
        s1.setAge(19);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(students.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = null;

        tx = session.beginTransaction();
        session.persist(s1);
        session.persist(s2);
        tx.commit();


        session.close();
        factory.close();

        System.out.println(s1);
    }
}