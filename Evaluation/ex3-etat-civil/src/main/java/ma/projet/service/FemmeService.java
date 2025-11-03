package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class FemmeService extends ServiceBase<Femme> {
    @Override protected Class<Femme> getEntityClass(){ return Femme.class; }

    public long getNombreEnfantsEntreDatesNative(int femmeId, LocalDate d1, LocalDate d2){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            Number n = (Number) s.createNamedQuery("Femme.nbrEnfantsEntre")
                    .setParameter("fid", femmeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getSingleResult();
            return n == null ? 0 : n.longValue();
        }
    }

    public List<Femme> getFemmesMarieesAuMoinsDeuxFois(){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.createNamedQuery("Femme.marieesAuMoinsDeuxFois", Femme.class).getResultList();
        }
    }

    public long countHommesMarieAQuatreFemmesEntre(LocalDate d1, LocalDate d2){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            // HQL + HAVING (plus simple qu'un Criteria complexe ici)
            java.util.List<Long> hommes = s.createQuery("""
                SELECT m.homme.id FROM Mariage m
                WHERE m.dateDebut BETWEEN :d1 AND :d2
                GROUP BY m.homme.id
                HAVING COUNT(m) >= 4
            """, Long.class)
            .setParameter("d1", d1)
            .setParameter("d2", d2)
            .getResultList();
            return hommes.size();
        }
    }
}
