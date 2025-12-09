public class Lecteur extends Personne {
    public Lecteur(String nom,String prenom,String email){
        super(prenom,nom,email);
    }
    public void afficherLecteur(){
        System.out.println("Liste des lecteurs");
        System.out.println("------ Info du lecteur ------");
        System.out.println("Prenom: "+getPrenom());
        System.out.println("Nom: "+getNom());
        System.out.println("Email: "+getEmail());
        System.out.println(" ------ Fin info du lecteur ------\n");
    }
}
