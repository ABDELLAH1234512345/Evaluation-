package ma.projet;

import ma.projet.beans.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        HibernateUtil.getSessionFactory();

        HommeService hommeService = new HommeService();
        FemmeService femmeService = new FemmeService();
        MariageService mariageService = new MariageService();

        // 5 hommes
        Homme h1 = new Homme("SALAH","SAID","0600000001","RABAT", LocalDate.of(1960,1,1));
        Homme h2 = new Homme("BILAL","OMAR","0600000002","RABAT", LocalDate.of(1965,2,2));
        Homme h3 = new Homme("AMINE","OHA","0600000003","CASA", LocalDate.of(1970,3,3));
        Homme h4 = new Homme("ZOUHAIR","AMINE","0600000004","FES", LocalDate.of(1975,4,4));
        Homme h5 = new Homme("YASSINE","YASSER","0600000005","AGADIR", LocalDate.of(1980,5,5));
        hommeService.create(h1); hommeService.create(h2); hommeService.create(h3); hommeService.create(h4); hommeService.create(h5);

        // 10 femmes
        Femme f1 = new Femme("SALMA","RAMI","0700000001","RABAT", LocalDate.of(1962,1,1));
        Femme f2 = new Femme("ASMAE","ALI","0700000002","RABAT", LocalDate.of(1966,1,1));
        Femme f3 = new Femme("WAFA","ALAOUI","0700000003","RABAT", LocalDate.of(1972,1,1));
        Femme f4 = new Femme("HIBA","ALAMI","0700000004","RABAT", LocalDate.of(1961,1,1));
        Femme f5 = new Femme("AYA","ZAHRA","0700000005","CASA", LocalDate.of(1975,1,1));
        Femme f6 = new Femme("WISAL","HAMDI","0700000006","FES", LocalDate.of(1976,1,1));
        Femme f7 = new Femme("SARA","OUALI","0700000007","FES", LocalDate.of(1978,1,1));
        Femme f8 = new Femme("RANIA","AZIZ","0700000008","AGADIR", LocalDate.of(1982,1,1));
        Femme f9 = new Femme("NADA","FARES","0700000009","AGADIR", LocalDate.of(1985,1,1));
        Femme f10= new Femme("JIHANE","SAFI","0700000010","RABAT", LocalDate.of(1986,1,1));
        femmeService.create(f1);femmeService.create(f2);femmeService.create(f3);femmeService.create(f4);femmeService.create(f5);
        femmeService.create(f6);femmeService.create(f7);femmeService.create(f8);femmeService.create(f9);femmeService.create(f10);

        // Mariages pour tests et pour l'exemple du sujet
        mariageService.create(new Mariage(h1, f4, LocalDate.of(1989,9,3), LocalDate.of(1990,9,3), 0));
        mariageService.create(new Mariage(h1, f1, LocalDate.of(1990,9,3), null, 4));
        mariageService.create(new Mariage(h1, f2, LocalDate.of(1995,9,3), null, 2));
        mariageService.create(new Mariage(h1, f3, LocalDate.of(2000,11,4), null, 3));

        mariageService.create(new Mariage(h2, f5, LocalDate.of(1992,1,1), null, 1));
        mariageService.create(new Mariage(h2, f6, LocalDate.of(1996,1,1), null, 2));

        mariageService.create(new Mariage(h3, f7, LocalDate.of(2001,1,1), null, 0));

        mariageService.create(new Mariage(h4, f8, LocalDate.of(2002,1,1), null, 0));

        mariageService.create(new Mariage(h5, f9, LocalDate.of(2003,1,1), null, 0));
        mariageService.create(new Mariage(h5, f10, LocalDate.of(2004,1,1), null, 0));
        mariageService.create(new Mariage(h5, f1, LocalDate.of(2005,1,1), null, 0));
        mariageService.create(new Mariage(h5, f2, LocalDate.of(2006,1,1), null, 0));

        // Affichage : liste des femmes
        System.out.println("Liste des femmes :");
        femmeService.getAll().forEach(f -> System.out.println(f.getNom() + " " + f.getPrenom()));

        // Femme la plus âgée
        Femme plusAgee = femmeService.getAll().stream()
                .min((a,b)->a.getDateNaissance().compareTo(b.getDateNaissance()))
                .orElse(null);
        System.out.println("\nFemme la plus âgée : " + (plusAgee==null? "N/A" : plusAgee.getNom()+" "+plusAgee.getPrenom()));

        // Epouses d'un homme entre deux dates
        System.out.println("\nEpouses de " + h1.getNom() + " entre 1990 et 2001 :");
        hommeService.getEpousesEntreDates(h1.getId(), LocalDate.of(1990,1,1), LocalDate.of(2001,12,31))
                .forEach(f -> System.out.println("- " + f.getNom() + " " + f.getPrenom()));

        // Nombre d'enfants d'une femme (native)
        long nb = femmeService.getNombreEnfantsEntreDatesNative(f1.getId(),
                LocalDate.of(1980,1,1), LocalDate.of(2020,12,31));
        System.out.println("\nEnfants de " + f1.getNom() + " entre 1980 et 2020 : " + nb);

        // Femmes mariées >= 2 fois
        System.out.println("\nFemmes mariées >= 2 fois :");
        femmeService.getFemmesMarieesAuMoinsDeuxFois()
                .forEach(f -> System.out.println("- " + f.getNom() + " " + f.getPrenom()));

        // Hommes mariés à 4 femmes entre deux dates
        long cnt = femmeService.countHommesMarieAQuatreFemmesEntre(LocalDate.of(2000,1,1), LocalDate.of(2010,12,31));
        System.out.println("\nHommes mariés à 4 femmes (2000-2010) : " + cnt);

        // Détails mariages d'un homme
        System.out.println("\nNom : " + h1.getNom() + " " + h1.getPrenom());
        List<Mariage> mariages = hommeService.getMariagesAvecDetails(h1.getId());
        System.out.println("Mariages En Cours :");
        int i=1;
        for (Mariage m : mariages) {
            if (m.getDateFin()==null) {
                System.out.printf("%d. Femme : %s %s   Date Début : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(), m.getDateDebut(), m.getNbrEnfant());
            }
        }
        System.out.println("\nMariages échoués :");
        i=1;
        for (Mariage m : mariages) {
            if (m.getDateFin()!=null) {
                System.out.printf("%d. Femme : %s %s   Date Début : %s    Date Fin : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(), m.getDateDebut(), m.getDateFin(), m.getNbrEnfant());
            }
        }
    }
}
