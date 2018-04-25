package com.joe.qiao.dataaccess.database;

import com.joe.qiao.model.entity.Butterfly;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 20/04/2018.
 */
public class HibernateTest {
    private SessionFactory sessionFactory;
    private Session session;
    public static void main(String[] args) {
        HibernateTest hibernateTest = new HibernateTest();
//        hibernateTest.testSave();
//        hibernateTest.testGet();
        hibernateTest.testQuery();
        
        hibernateTest.closeSession();
    }

    private void closeSession() {
        session.close();
        sessionFactory.close();
    }

    public HibernateTest(){
        Configuration configuration = new Configuration().configure();
        sessionFactory = configuration.buildSessionFactory();
        session = sessionFactory.openSession();
    }
    
    private void testQuery() {
        System.out.println( "testHQLWithPagination begins ......." );

        session.beginTransaction();
//        Query query = session.createQuery( "from Butterfly  WHERE (name = :name)");
//        query.setParameter("name","newButterfly3");
        Query query = session.createQuery( "from Butterfly  WHERE (name = ?)");
        query.setParameter(0,"newButterfly3");
        List<Butterfly> list = (List<Butterfly>) query.list();
        
        session.getTransaction().commit();
        System.out.println( "Size of list is " + list.size() );
        System.out.println( "testHQLWithPagination ends ......." );
    }

    private void testSave(){
        session.beginTransaction();
        Butterfly butterfly = new Butterfly();
        butterfly.setName("newButterfly3");
        session.persist(butterfly);
        session.getTransaction().commit();
       
    }
    
    private void testGet(){
        session.beginTransaction();
        Butterfly bu = session.get(Butterfly.class,9959l);
        session.getTransaction().commit();
    }
}
