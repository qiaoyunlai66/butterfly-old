package com.joe.qiao.dataaccess.database;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
import java.util.Properties;

import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.model.entity.Butterfly;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;


public class HibernateUtils {
    
    public final static ButterflyLogger logger = ButterflyLogger.getLogger(HibernateUtils.class);

    public static final ThreadLocal threadLocal = new ThreadLocal();

    //XML based configuration
    private SessionFactory sessionFactory;

    //Property based configuration
    private SessionFactory sessionJavaConfigFactory;
    
    private Session session;
    
    private static HibernateUtils hibernateUtils;
    
    public static HibernateUtils getHibernateUtils(){
        if(hibernateUtils==null)hibernateUtils=new HibernateUtils();
        return hibernateUtils;
    }
    private HibernateUtils(){
        buildSessionFactory();
    }

    private SessionFactory buildSessionFactory() {
        try {
            // Create the SessionFactory from hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            logger.info("Hibernate Configuration loaded");

            //ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().build();
          //  logger.info("Hibernate serviceRegistry created");

            sessionFactory = configuration.buildSessionFactory();
            
            if(sessionFactory!=null)session=sessionFactory.openSession();

            return sessionFactory;
        }
        catch (Throwable ex) {
            // Make sure you log the exception, as it might be swallowed
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    @Deprecated
    private SessionFactory buildSessionJavaConfigFactory() {
        try {
            Configuration configuration = new Configuration();

            //Create Properties, can be read from property files too
            Properties props = new Properties();
            props.put("hibernate.connection.driver_class", "com.mysql.jdbc.Driver");
            props.put("hibernate.connection.url", "jdbc:mysql://localhost/Book");
            props.put("hibernate.connection.username", "root");
            props.put("hibernate.connection.password", "");
            props.put("hibernate.current_session_context_class", "thread");

            configuration.setProperties(props);

            //we can set mapping file or class with annotation
            //addClass(Employee1.class) will look for resource
            // com/journaldev/hibernate/model/Employee1.hbm.xml (not good)
           // configuration.addAnnotatedClass(Book1.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
            logger.info("Hibernate Java Config serviceRegistry created");

            SessionFactory sessionFactory = configuration.buildSessionFactory(serviceRegistry);

            return sessionFactory;
        }
        catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public SessionFactory getSessionFactory() {
        if(sessionFactory == null) sessionFactory = buildSessionFactory();
        return sessionFactory;
    }
    
    public Session getSession(){
        if(session==null){
            session = getSessionFactory()==null?null:sessionFactory.openSession();
        }
        return session;
    }

    @Deprecated
    private SessionFactory getSessionJavaConfigFactory() {
        if(sessionJavaConfigFactory == null) sessionJavaConfigFactory = buildSessionJavaConfigFactory();
        return sessionJavaConfigFactory;
    }

}
