package com.inventory.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil — Singleton helper that builds and provides the SessionFactory.
 *
 * The SessionFactory is expensive to create (it reads hibernate.cfg.xml,
 * sets up connection pools, etc.) so we build it exactly once and reuse it
 * throughout the application.
 */
public class HibernateUtil {

    /** The single SessionFactory instance for the whole application. */
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Reads src/main/resources/hibernate.cfg.xml automatically
            return new Configuration()
                    .configure()        // loads hibernate.cfg.xml from classpath
                    .buildSessionFactory();
        } catch (Exception ex) {
            System.err.println("SessionFactory creation FAILED: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Returns the application-wide SessionFactory.
     * Call this to open individual Sessions.
     */
    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    /**
     * Closes the SessionFactory and releases all resources.
     * Call this once when the application shuts down.
     */
    public static void shutdown() {
        getSessionFactory().close();
        System.out.println("[HibernateUtil] SessionFactory closed.");
    }
}
