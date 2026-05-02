package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        
        SessionFactory sessionFactory = config.buildSessionFactory();
        Session session = sessionFactory.openSession();

        System.out.println("--- Starting Hibernate Operations ---");

       
        Transaction insertTx = session.beginTransaction();
        Payment payment1 = new Payment(101, "Alice Smith", "2026-05-02", "Completed");
        Payment payment2 = new Payment(102, "Bob Jones", "2026-05-03", "Pending");

        session.save(payment1);
        session.save(payment2);

        insertTx.commit();
        System.out.println("Records successfully inserted.");

        
        Transaction deleteTx = session.beginTransaction();

        String hqlDelete = "DELETE FROM Payment p WHERE p.id = :paymentId";
        Query deleteQuery = session.createQuery(hqlDelete);
        deleteQuery.setParameter("paymentId", 101); 

        int deletedCount = deleteQuery.executeUpdate();
        deleteTx.commit();
        
        System.out.println(deletedCount + " record(s) deleted successfully.");

        session.close();
        sessionFactory.close();
       
    }
}