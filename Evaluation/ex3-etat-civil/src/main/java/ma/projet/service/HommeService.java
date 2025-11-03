package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class HommeService extends ServiceBase<Homme> {
    @Override protected Class<Homme> getEntityClass(){ return Homme.class; }

    public List<Femme> getEpousesEntreDates(int hommeId, LocalDate d1, LocalDate d2){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("""
                SELECT m.femme FROM Mariage m
                WHERE m.homme.id = :hid AND m.dateDebut BETWEEN :d1 AND :d2
                ORDER BY m.dateDebut
            """, Femme.class)
            .setParameter("hid", hommeId)
            .setParameter("d1", d1)
            .setParameter("d2", d2)
            .getResultList();
        }
    }

    public List<Mariage> getMariagesAvecDetails(int hommeId){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("""
                SELECT m FROM Mariage m
                JOIN FETCH m.femme
                WHERE m.homme.id = :hid
                ORDER BY m.dateDebut
            """, Mariage.class)
            .setParameter("hid", hommeId)
            .getResultList();
        }
    }
}
