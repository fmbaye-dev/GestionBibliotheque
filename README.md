# Projet Gestion Bibliothèque - Java

## Contexte

Ce projet consiste à développer une application de gestion d'une bibliothèque.  
L'application permet à un bibliothécaire de gérer les livres et les emprunts, et aux lecteurs de consulter et emprunter des livres disponibles.  
Le projet met en œuvre les concepts de **programmation orientée objet** en Java : encapsulation, héritage, polymorphisme, collections et gestion des exceptions.


## Fonctionnalités

### Pour le Bibliothécaire
- Ajouter de nouveaux livres (mise à jour du stock si le livre existe déjà)  
- Rechercher des livres par titre ou par auteur  
- Afficher tous les livres ou uniquement les livres disponibles  
- Supprimer un livre  
- Afficher la liste des lecteurs ayant emprunté des livres  
- Gérer les emprunts et retours des livres

### Pour le Lecteur
- Rechercher un livre par titre ou auteur  
- Consulter les livres disponibles  
- Emprunter un livre  
- Retourner un livre


## Structure des classes

| Classe               | Description                                                     |
|----------------------|-----------------------------------------------------------------|
| `Personne`           | Classe de base pour les personnes (bibliothécaire et lecteur)   |
| `Bibliothecaire`     | Gestion des livres, des emprunts et menus interactifs           |
| `Livre`              | Informations sur un livre, gestion du stock, disponibilité      |
| `Lecteur`            | Informations sur un lecteur                                     |
| `Emprunt`            | Association entre un livre et un lecteur avec la date d'emprunt |
| `TestBibliotheque`   | Classe principale pour exécuter l'application                   |


## Technologies utilisées

- **Java 8 ou supérieur**  
- **Collections Java** : `ArrayList` pour stocker les livres et emprunts  
- **Gestion des exceptions** pour contrôler les erreurs et cas particuliers


## Exemple d'utilisation
**Le bibliothécaire peut ajouter un livre :**

```
Livre livre1 = new Livre("1984", "George Orwell", 2020, 5);
bibliothecaire.ajouterLivre(livre1);
```

**Le lecteur peut emprunter un livre :**

```
bibliothecaire.emprunterParTitre("1984");
```

**Afficher les livres disponibles :**

```
bibliothecaire.affichesLesLivresDisponible();
```

**Retourner un livre emprunté :**

```
bibliothecaire.retournerLivreParTitre("1984");
```

## Notes
- Le projet est entièrement orienté objet et utilise des collections pour stocker les livres et les emprunts.
- La gestion des exceptions permet de traiter les erreurs comme livre non disponible ou lecteur inexistant.
- L'interface est console interactive avec menus pour le bibliothécaire et le lecteur.


## Auteur
- Fatou Gaye Mbaye
- Ndéye Amy Ciss
