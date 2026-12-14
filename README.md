# Gestion des cartes grises — Application Java

Projet réalisé dans le cadre de l'épreuve **E6 du BTS SIO option SLAM** (conception et développement d'applications).

**Auteur :** Assil MOUDA

## Contexte

Concepteur et développeur à la Direction des systèmes d'information d'une préfecture, je reprends l'application Java de gestion des cartes grises laissée par un collègue. La mission consiste à permettre la **gestion des propriétés de véhicules** (un véhicule appartenant à un propriétaire) depuis le bouton « Gestion des propriétés » : consulter, ajouter, modifier et supprimer une propriété.

## Technologies

| Élément | Choix |
|---|---|
| Langage | Java 21 |
| Architecture | MVC (Modèle – Vue – Contrôleur) |
| Interface graphique | Swing |
| Accès aux données | JDBC avec requêtes préparées (`PreparedStatement`) |
| Base de données | MySQL 5.7 (via MAMP) |
| Pilote | MySQL Connector/J 9.1.0 (`lib/`) |

## Contenu du dépôt

```
├── mouda-assil-projet-cartes-grises-java/   Code source de l'application
│   ├── img/                                 Image de l'écran d'accueil
│   ├── lib/                                 Pilote MySQL (Connector/J)
│   └── src/
│       ├── config/                          Connexion à la base (DBConnection)
│       ├── models/                          Modèles + requêtes SQL (Marque, Modele, Vehicule, Proprietaire, Propriete)
│       ├── controllers/                     Contrôleurs
│       ├── views/                           Fenêtres Swing
│       └── Main.java                        Point d'entrée
└── BDD cartes grises/
    ├── bdd_cartes_grises_mouda_assil.sql    Création de la base et des tables
    ├── data_cartes_grises_mouda_assil.sql   Données de test
    ├── mcd-cartes-grises.png                Modèle conceptuel de données
    └── mpd-cartes-grises.png                Modèle physique de données
```

## Base de données

Base `mouda_assil_cartes_grises`, 5 tables : `MARQUE`, `MODELE`, `VEHICULE`, `PROPRIETAIRE` et `POSSEDER` (table de liaison entre propriétaires et véhicules, avec les dates de début et de fin de propriété).

Installation dans MySQL :

1. exécuter `BDD cartes grises/bdd_cartes_grises_mouda_assil.sql` ;
2. exécuter `BDD cartes grises/data_cartes_grises_mouda_assil.sql`.

## Lancer l'application

1. Démarrer MySQL (MAMP).
2. Créer un utilisateur MySQL dédié avec des droits limités, par exemple :
   ```sql
   CREATE USER 'cartes_grises_app'@'localhost' IDENTIFIED BY 'mot_de_passe';
   GRANT SELECT, INSERT, UPDATE, DELETE ON mouda_assil_cartes_grises.* TO 'cartes_grises_app'@'localhost';
   ```
3. Dans `mouda-assil-projet-cartes-grises-java`, copier `db.properties.example` en `db.properties` et y mettre l'URL, l'utilisateur et le mot de passe. Ce fichier n'est jamais envoyé sur GitHub.
4. Ouvrir le dossier `mouda-assil-projet-cartes-grises-java` dans VS Code (Extension Pack for Java), ajouter `lib/mysql-connector-j-9.1.0.jar` aux bibliothèques, puis lancer `Main.java`.

## Sécurité

- **Injections SQL** : toutes les requêtes utilisent des requêtes préparées (`PreparedStatement`).
- **Contrôle des saisies** : champs obligatoires ; dates au format strict JJ/MM/AAAA (date réelle, année entre 1900 et 2100) ; date de fin postérieure ou égale à la date de début ; règles revérifiées dans le modèle.
- **Affichage** : l'interprétation HTML de Swing est désactivée dans les tableaux et les listes (`views/SecuriteVue`).
- **Identifiants** : aucun mot de passe dans le code ; ils sont lus dans `db.properties` (exclu de Git).
- **Moindre privilège** : l'application utilise un compte MySQL limité à `SELECT`, `INSERT`, `UPDATE`, `DELETE` sur sa seule base.
