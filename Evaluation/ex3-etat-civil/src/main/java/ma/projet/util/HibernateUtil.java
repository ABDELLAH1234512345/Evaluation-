package ma.projet.util;

import ma.projet.beans.*;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import java.io.InputStream;
import java.util.Properties;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Properties props = new Properties();
                try (InputStream in = HibernateUtil.class.getClassLoader().getResourceAsStream("application.properties")) {
                    if (in != null) props.load(in);
                }
                Configuration cfg = new Configuration();
                cfg.setProperties(props);

                cfg.addAnnotatedClass(Personne.class);
                cfg.addAnnotatedClass(Homme.class);
                cfg.addAnnotatedClass(Femme.class);
                cfg.addAnnotatedClass(Mariage.class);

                sessionFactory = cfg.buildSessionFactory(new StandardServiceRegistryBuilder()
                        .applySettings(cfg.getProperties()).build());
            } catch (Exception e) {
                throw new RuntimeException("Erreur Hibernate", e);
            }
        }
        return sessionFactory;
    }
}
