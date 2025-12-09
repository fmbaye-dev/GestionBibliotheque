import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bibliothecaire extends Personne{
    private List<Livre> listeLivre = new ArrayList<>();
    private List<Emprunt> listeEmprunt = new ArrayList<>();

    public  Bibliothecaire(String prenom, String nom, String email){
        super(prenom, nom, email);
    }

    public  void ajouterLivre(Livre l){
        for (int i = 0;i<listeLivre.size();i++){
            Livre livreExistant = listeLivre.get(i);

                if(livreExistant.getAuteur().equals(l.getAuteur())
                        && livreExistant.getTitre().equals(l.getTitre())
                        && livreExistant.getAnnee() == l.getAnnee()){
                    livreExistant.setNbExemplaire(livreExistant.getNbExemplaire()+l.getNbExemplaire());
                    System.out.println("Stock mis a jour");
                    return;
                }
        }
        listeLivre.add(l);
        System.out.println("Nouveau livre ajouter avec succes\n");
    }
    public void rechercherLivreParTitre(String titre) {
        try {
            boolean trouve = false;

            for (int i = 0; i < listeLivre.size(); i++) {
                Livre l = listeLivre.get(i);
                if (l.getTitre() != null && l.getTitre().equals(titre)) {
                    System.out.println("Livre recherché : " + titre);
                    l.afficherLivre();
                    trouve = true;
                }
            }
            if (!trouve) {
                throw new Exception("Aucun livre trouvé avec le titre '" + titre+"'");
            }

        } catch (Exception e) {
            System.out.println("Désolé : " + e.getMessage());
        }
    }

    public void rechercherLivreParAuteur(String auteur) {
        try {
            boolean trouver = false;

            for (int i = 0; i < listeLivre.size(); i++) {
                Livre l = listeLivre.get(i);
                if (l.getAuteur() != null && l.getAuteur().equals(auteur)) {
                    System.out.println("Auteur recherché : " +auteur);
                    l.afficherLivre();
                    trouver = true;
                }
            }
            if (!trouver) {
                throw new Exception("Aucun livre de cet auteur '\"+auteur+\"' trouvé ");
            }

        } catch (Exception e) {
            System.out.println("Désolé : " + e.getMessage());
        }
    }

    public void affichesTousLesLivres() {
        try {
                for (int i = 0; i < listeLivre.size(); i++) {
                    Livre l = listeLivre.get(i);
                    l.afficherLivre();
                }
                if (listeLivre.isEmpty()) {
                    throw new Exception("Aucun livre dans la bibliothèque.");
                }
        } catch (Exception e) {
            System.out.println("Désolé : " + e.getMessage());
        }
    }

    public void affichesLesLivresDisponible(){
        try {
            for (int i = 0; i < listeLivre.size(); i++) {
                Livre l = listeLivre.get(i);
                if (l.estDisponible())
                    l.afficherLivre();
            }
            if (listeLivre.isEmpty()) {
                throw new Exception("Aucun livre disponible");
            }
        } catch (Exception e) {
            System.out.println("Désolé : " + e.getMessage());
        }
    }

    public void supprimerLivreParTitre(String titre, String auteur) {
        try {
            boolean supprime = false;

            for (int i = 0; i < listeLivre.size(); i++) {
                Livre l = listeLivre.get(i);

                if (l.getTitre() != null && l.getTitre().equals(titre)
                        && l.getAuteur().equals(auteur)) {
                    listeLivre.remove(i);
                    System.out.println("Le livre \"" + titre + "\" de l'auteur \"" + auteur + "\" a été supprimé avec succès !");
                    supprime = true;
                    break;
                }
            }
            if (!supprime) {
                throw new Exception("Aucun livre trouvé avec le titre : " + titre);
            }
        } catch (Exception e) {
            System.out.println("Pas de suppression: " + e.getMessage());
        }
    }

    public void afficherTousLesLecteur(){
        if (listeEmprunt.isEmpty()){
            System.out.println("Aucun lecteur enregistré\n");
        }else {
            for (int i = 0;i<listeEmprunt.size();i++){
                Lecteur lecteurActuel = listeEmprunt.get(i).getLecteur();
                boolean dejaAfficher = false;

                for(int j = 0; j < i; j++){
                    Lecteur lecteurPrecedent = listeEmprunt.get(j).getLecteur();
                    if(lecteurActuel.getNom().equals(lecteurPrecedent.getNom())
                            && lecteurActuel.getPrenom().equals(lecteurPrecedent.getPrenom())
                            && lecteurActuel.getEmail().equals(lecteurPrecedent.getEmail())){
                        dejaAfficher = true;
                        break;
                    }
                }
                if(!dejaAfficher){
                    lecteurActuel.afficherLecteur();
                }
            }
        }
    }

    public void enregistrerEmprunt(Livre l,Lecteur lec){
        if (l.estDisponible()){
            listeEmprunt.add(new Emprunt(l, lec));
            l.emprunter();
            System.out.println("Emprunt avec succes\n");
        }
    }
    public void listeLivreEmpruner() {
        try {
            for (int i = 0; i < listeEmprunt.size(); i++) {
                Emprunt emp = listeEmprunt.get(i);
                emp.afficherEmprunt();
            }
            if (listeEmprunt.isEmpty()){
                throw new Exception("Aucun emprunt effectué\n");
            }
        } catch (Exception e) {
            System.out.println("Désolé : " + e.getMessage());
        }
    }
    public void emprunterParTitre(String titre){
        Scanner tl = new Scanner(System.in);
        Livre livreTrouve = null;
        for (int i=0;i<listeLivre.size();i++){
            Livre livre = listeLivre.get(i);
            if (livre.getTitre().equals(titre)){
                livreTrouve=livre;
                break;
            }
        }
        if (livreTrouve==null){
            System.out.println("Livre \""+titre+"\" non trouvé\n");
             return;
        }
        if (livreTrouve.getNbExemplaire()==0){
            System.out.println("Livre \""+titre+"\" est plus disponible\n");
            return;
        }
        System.out.print("Nom du lecteur: ");
        String nom = tl.nextLine();
        System.out.print("Prenom du lecteur: ");
        String prenom = tl.nextLine();
        System.out.print("Email du lecteur: ");
        String email = tl.nextLine();
        Lecteur lecteur = new Lecteur(nom,prenom,email);
        enregistrerEmprunt(livreTrouve,lecteur);

    }

    public void retournerLivreParTitre(String titre){
        for (int i=0;i< listeEmprunt.size();i++){
            Emprunt emprunt = listeEmprunt.get(i);
            if (emprunt.getLivre().getTitre().equals(titre)){
                Livre livre = emprunt.getLivre();
                livre.retourner();
                listeEmprunt.remove(i);
                System.out.println("Livre \""+titre+"\" retourné avec succès\n");
                return;
            }
        }
        System.out.println("Aucun emprunt trouvé pour le livre "+titre+"\n");
    }

    public void menuPrincipal(){
        Scanner user = new Scanner(System.in);
        String  users;
        String pwd;
        do {
            System.out.println("\nEtes vous:");
            System.out.println("1.Bibliothecaire:");
            System.out.println("2.Lecteur:");
            System.out.println("0.Quitter:");
            System.out.print("Votre choix: ");
            users = user.nextLine();
            if (users.equals("1")){
                System.out.print("Saisissez le mot de passe: ");
                pwd = user.nextLine();
                if(!pwd.equals("admin")){
                    System.out.println("Mot de passe incorrecte");
                }else{
                    menuBibliotheque();
                }
            } else if (users.equals("2")) {
                menuLecteur();
            }
        }while (!users.equals("0"));
        if(users.equals("0")){
            System.out.println("Au revoir!");
            user.close();
            System.exit(0);
        }
    }

    public void menuLecteur(){
        Scanner choix = new Scanner(System.in);
        do {
            System.out.println("------------MENU---------");
            System.out.println("1.Rechercher livre par son titre");
            System.out.println("2.Rechercher livre par son auteur");
            System.out.println("3.Afficher Liste des livres disponibles");
            System.out.println("4.Emprunter livre");
            System.out.println("5.Retourner Livre");
            System.out.println("6.Menu principal");
            System.out.println("0.Quitter");
            System.out.print("Votre choix: ");
            String choice = choix.nextLine().trim();

            switch (choice){
                case "1":
                    System.out.print("Donner le titre du live: ");
                    String title =choix.nextLine().trim();
                    rechercherLivreParTitre(title);
                    break;
                case "2":
                    System.out.print("Donner l'auteur: ");
                    String titleA =choix.nextLine().trim();
                    rechercherLivreParAuteur(titleA);
                    break;
                case "3":
                    affichesLesLivresDisponible();
                    break;
                case "4":
                    System.out.print("Donner le titre du livre à emprunter: ");
                    String tl = choix.nextLine();
                    emprunterParTitre(tl);
                    break;
                case "5":
                    System.out.print("Donner le titre du livre à retourné: ");
                    String tlr = choix.nextLine();
                    retournerLivreParTitre(tlr);
                    break;
                case "6":
                    menuPrincipal();
                    break;
                case "0":
                    System.out.println("Au revoir!");
                    choix.close();
                    System.exit(0);
                    break;
            }
        } while (true);
    }

    public void menuBibliotheque(){
        Scanner choix = new Scanner(System.in);
        String choice;
        do {
            System.out.println("------------MENU---------");
            System.out.println("1.Ajouter Livre");
            System.out.println("2.Rechercher livre par son titre");
            System.out.println("3.Rechercher livre par son auteur");
            System.out.println("4.Afficher Liste des livres");
            System.out.println("5.Afficher Liste des livres empruntés");
            System.out.println("6.Supprimer livre");
            System.out.println("7.Afficher Liste lecteurs");
            System.out.println("8.Menu principal");
            System.out.println("0.Quitter");
            System.out.print("Votre choix: ");
            choice = choix.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("-Titre: ");
                    String title = choix.nextLine().trim();
                    System.out.print("-Auteur: ");
                    String auteur = choix.nextLine().trim();
                    System.out.print("-Annee: ");
                    int year = Integer.parseInt(choix.nextLine().trim());
                    System.out.print("-Nombre exemplaire: ");
                    int nbExemple = Integer.parseInt(choix.nextLine().trim());
                    Livre l1 = new Livre(title, auteur, year, nbExemple);
                    ajouterLivre(l1);
                    break;
                case "2":
                    System.out.print("Donner le titre du livre: ");
                    String titlR = choix.nextLine().trim();
                    rechercherLivreParTitre(titlR);
                    break;
                case "3":
                    System.out.print("Donner l'auteur: ");
                    String titleA =choix.nextLine().trim();
                    rechercherLivreParAuteur(titleA);
                    break;
                case "4":
                    affichesTousLesLivres();
                    break;
                case "5":
                    listeLivreEmpruner();
                    break;
                case "6":
                    System.out.print("Saisir le titre du livre à supprimer: ");
                    String titlS = choix.nextLine().trim();
                    System.out.print("Saisir l'auteur du livre à supprimer: ");
                    String titlA = choix.nextLine().trim();
                    supprimerLivreParTitre(titlS,titlA);
                    break;
                case "7":
                    afficherTousLesLecteur();
                    break;
                case "8":
                    menuPrincipal();
                    break;
                case "0":
                    System.out.println("Au revoir!");
                    choix.close();
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
