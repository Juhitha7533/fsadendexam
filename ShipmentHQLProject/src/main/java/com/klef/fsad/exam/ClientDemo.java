package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Shipment s = new Shipment(101, "Electronics", new Date(), "In Transit", "Hyderabad");
        session.save(s);
        System.out.println("Inserted successfully");

        // DELETE using HQL
        String hql = "DELETE FROM Shipment WHERE id = :sid";
        Query query = session.createQuery(hql);
        query.setParameter("sid", 101);

        int result = query.executeUpdate();

        if(result > 0)
            System.out.println("Deleted successfully");
        else
            System.out.println("Record not found");

        tx.commit();
        session.close();
    }
}