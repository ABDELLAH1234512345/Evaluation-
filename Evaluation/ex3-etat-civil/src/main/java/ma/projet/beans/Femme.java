package ma.projet.beans;

import javax.persistence.*;

@Entity
@Table(name = "femme")
@NamedQueries({
        @NamedQuery(name = "Femme.marieesAuMoinsDeuxFois",
                query = "SELECT f FROM Femme f WHERE (SELECT COUNT(m) FROM Mariage m WHERE m.femme = f) >= 2")
})
@NamedNativeQuery(
        name = "Femme.nbrEnfantsEntre",
        query = "SELECT COALESCE(SUM(nbr_enfant),0) FROM mariage WHERE femme_id = :fid AND date_debut BETWEEN :d1 AND :d2"
)
public class Femme extends Personne {
    public Femme(){}
    public Femme(String nom, String prenom, String telephone, String adresse, java.time.LocalDate dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }
}
