import java.time.LocalDate;

public class Emprunt {
    private Livre livre;
    private Lecteur lecteur;
    private LocalDate dateEmprunt;

    public Emprunt(Livre livre, Lecteur lecteur) {
        this.livre = livre;
        this.lecteur = lecteur;
        this.dateEmprunt = LocalDate.now();
    }

    public Livre getLivre() { return livre; }

    public Lecteur getLecteur(){return lecteur;}

    public void afficherEmprunt(){
        System.out.println("---Infos sur l'emprunt----");
        System.out.println("Titre: "+livre.getTitre());
        System.out.println("Auteur: "+livre.getAuteur());
        System.out.println("Année: "+livre.getAnnee());
        System.out.println("Nombre exemplaire: "+livre.getNbExemplaire());
        System.out.println("Prenom  et Nom du lecteur: "+lecteur.getPrenom()+" "+lecteur.getNom());
        System.out.println("Date d'emprunt: "+dateEmprunt);
        System.out.println("---Fin infos sur l'emprunt----\n");
    }
}
