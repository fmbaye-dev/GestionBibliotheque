public class Livre {
    private  String titre;
    private  String auteur;
    private  int annee;
    private int nbExemplaire;

    public Livre(String titre,String auteur,int annee,int nbExemplaire){
        this.annee=annee;
        this.auteur=auteur;
        this.titre=titre;
        this.nbExemplaire = nbExemplaire;
    }

    public String getTitre() {return titre;}

    public int getAnnee(){return annee;}

    public String getAuteur(){return auteur;}

    public int getNbExemplaire() {return nbExemplaire;}

    public void setNbExemplaire(int nbExemplaire){this.nbExemplaire = nbExemplaire;}

    public void afficherLivre(){
        System.out.println("------ Info du livre ------");
        System.out.println("Titre: "+getTitre());
        System.out.println("Auteur: "+getAuteur());
        System.out.println("Année: "+getAnnee());
        System.out.println("Nombre exemplaire: "+getNbExemplaire());
        System.out.println(" ------ Fin info du livre ------\n");
    }
    public boolean estDisponible(){
        return this.nbExemplaire>0;

    }
    public void emprunter(){
        if (this.nbExemplaire>0){
            this.nbExemplaire--;
        }
    }
    public void retourner(){
         this.nbExemplaire++;
    }
}
