package org.example;

import jakarta.persistence.EntityManagerFactory;
import org.example.model.Item;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Properties;

public class DataConfig {

    public static SessionFactory createSessionFactory(){
        Configuration configuration = new Configuration();
        configuration.configure().addAnnotatedClass(Item.class);
        ServiceRegistry serviceRegistry = configuration.getStandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .build();
       return configuration.buildSessionFactory(serviceRegistry);

    }

    public static EntityManagerFactory createEmf(SessionFactory sessionFactory){
        return sessionFactory.unwrap(EntityManagerFactory.class);
    }
}
