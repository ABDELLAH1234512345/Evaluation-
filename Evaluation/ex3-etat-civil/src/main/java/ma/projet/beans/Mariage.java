package ma.projet.beans;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mariage")
public class Mariage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne @JoinColumn(name="homme_id")
    private Homme homme;

    @ManyToOne @JoinColumn(name="femme_id")
    private Femme femme;

    @Column(name="date_debut")
    private LocalDate dateDebut;

    @Column(name="date_fin")
    private LocalDate dateFin;

    @Column(name="nbr_enfant")
    private int nbrEnfant;

    public Mariage(){}
    public Mariage(Homme homme, Femme femme, LocalDate dateDebut, LocalDate dateFin, int nbrEnfant) {
        this.homme = homme; this.femme = femme; this.dateDebut = dateDebut; this.dateFin = dateFin; this.nbrEnfant = nbrEnfant;
    }

    public Integer getId() { return id; }
    public Homme getHomme() { return homme; }
    public Femme getFemme() { return femme; }
    public LocalDate getDateDebut() { return dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public int getNbrEnfant() { return nbrEnfant; }

    public void setHomme(Homme homme) { this.homme = homme; }
    public void setFemme(Femme femme) { this.femme = femme; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public void setNbrEnfant(int nbrEnfant) { this.nbrEnfant = nbrEnfant; }

    public boolean enCours(){ return dateFin == null; }
}
