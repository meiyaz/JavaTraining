package com.training.database.jpa;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private HibernateUtil() {
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null && !SESSION_FACTORY.isClosed()) {
            SESSION_FACTORY.close();
        }
    }

    private static SessionFactory buildSessionFactory() {
        Properties properties = loadProperties();

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySetting("hibernate.connection.driver_class", properties.getProperty("db.driver"))
                .applySetting("hibernate.connection.url", properties.getProperty("db.url"))
                .applySetting("hibernate.connection.username", properties.getProperty("db.username"))
                .applySetting("hibernate.connection.password", properties.getProperty("db.password"))
                .applySetting("hibernate.hbm2ddl.auto", properties.getProperty("hibernate.hbm2ddl.auto", "update"))
                .applySetting("hibernate.show_sql", properties.getProperty("hibernate.show_sql", "true"))
                .applySetting("hibernate.format_sql", properties.getProperty("hibernate.format_sql", "true"))
                .applySetting("hibernate.dialect", properties.getProperty("hibernate.dialect"))
                .build();

        try {
            return new MetadataSources(registry)
                    .addAnnotatedClass(Student.class)
                    .buildMetadata()
                    .buildSessionFactory();
        } catch (RuntimeException exception) {
            StandardServiceRegistryBuilder.destroy(registry);
            throw exception;
        }
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = HibernateUtil.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("application.properties not found for jpa-hibernate module");
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load Hibernate properties", exception);
        }
    }
}
