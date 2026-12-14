package models;

import config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant la propriétés d’un véhicule par un propriétaire
 * --------------------------------------------------------------------
 * Objectifs pédagogiques BTS SIO :
 * 1. Comprendre les relations many-to-many entre propriétaires et véhicules.
 * 2. Manipuler les clés étrangères (idProprietaire et idVehicule).
 * 3. Gérer les dates de début et fin de propriétés avec java.sql.Date.
 * 4. Effectuer des opérations CRUD via JDBC (INSERT, UPDATE, DELETE, SELECT).
 * 5. Utiliser PreparedStatement pour sécuriser les requêtes SQL.
 * 6. Retourner des listes d’objets pour affichage dans une JTable.
 * 7. Vérifier l'existence d'un enregistrement avant modification/suppression (logique métier).
 */
public class Propriete {

    private int idProprietaire;
    private int idVehicule;
    private Date dateDebut;
    private Date dateFin;

    // ================== GETTERS / SETTERS ==================
    /**
     * Objectif pédagogique : apprendre à encapsuler les attributs et fournir
     * des accesseurs (getters/setters) pour manipuler les données d'un modèle.
     */
    public int getIdProprietaire() { return idProprietaire; }
    public void setIdProprietaire(int idProprietaire) { this.idProprietaire = idProprietaire; }

    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }

    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }

    // ================== DAO / CRUD ==================

    /**
     * Récupérer toutes les propriétés
     * --------------------------------
     * Objectifs pédagogiques :
     * - Expliquer la construction d'une requête SELECT.
     * - Parcourir un ResultSet pour construire des objets métier.
     * - Gérer les ressources JDBC avec try-with-resources.
     *
     * return liste de toutes les propriétés
     */
    public static List<Propriete> getAllProprietes() {
        List<Propriete> liste = new ArrayList<>();
        String sql = "SELECT * FROM POSSEDER";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Propriete p = new Propriete();
                p.setIdProprietaire(rs.getInt("id_proprietaire"));
                p.setIdVehicule(rs.getInt("id_vehicule"));
                p.setDateDebut(rs.getDate("date_debut_propriete"));
                p.setDateFin(rs.getDate("date_fin_propriete"));
                liste.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Erreur getAllProprietes : " + e.getMessage());
        }

        return liste;
    }

    /**
     * Vérifie si une propriétés existe déjà
     * --------------------------------------
     * Objectifs pédagogiques :
     * - Utiliser COUNT(*) pour tester l'existence d'un enregistrement.
     * - Prévenir les doublons au niveau applicatif.
     *
     * param idProprietaire identifiant du propriétaire
     * param idVehicule identifiant du véhicule
     * return true si la propriétés existe, false sinon
     */
    public static boolean existsPropriete(int idProprietaire, int idVehicule) {
        String sql = "SELECT COUNT(*) FROM POSSEDER WHERE id_proprietaire=? AND id_vehicule=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProprietaire);
            ps.setInt(2, idVehicule);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Erreur existsPropriete : " + e.getMessage());
        }
        return false;
    }

    /**
     * Ajouter une propriété
     * ----------------------
     * Objectifs pédagogiques :
     * - Construire et exécuter une requête INSERT via PreparedStatement.
     * - Protéger l'application contre les doublons en vérifiant l'existence avant insertion.
     * - Manipuler les types java.sql.Date pour stocker des dates en base.
     *
     * param idProprietaire identifiant du propriétaire
     * param idVehicule identifiant du véhicule
     * param dateDebut date de début de propriétés
     * param dateFin date de fin de propriétés
     * return true si l'ajout a réussi, false sinon
     */
    public static boolean addPropriete(int idProprietaire, int idVehicule, Date dateDebut, Date dateFin) {

    }

    /**
     * Modifier une propriété (dates uniquement)
     * ------------------------------------------
     * Objectifs pédagogiques :
     * - Comprendre la logique de mise à jour (UPDATE) ciblée par clé composée.
     * - Vérifier l'existence avant modification pour éviter les erreurs métier.
     * - Adapter les paramètres pour correspondre au contrôleur (idProprietaire, idVehicule, dateDebut, dateFin).
     *
     * param idProprietaire identifiant du propriétaire (clé composée)
     * param idVehicule identifiant du véhicule (clé composée)
     * param dateDebut nouvelle date de début
     * param dateFin nouvelle date de fin
     * return true si la modification a réussi, false sinon
     */
    public static boolean updatePropriete(int idProprietaire, int idVehicule, Date dateDebut, Date dateFin) {
      
    }

    /**
     * Supprimer une propriété
     * ------------------------
     * Objectifs pédagogiques :
     * - Expliquer la suppression conditionnelle via DELETE.
     * - Vérifier l'existence avant suppression pour montrer une bonne pratique métier.
     *
     * param idProprietaire identifiant du propriétaire
     * param idVehicule identifiant du véhicule
     * return true si la suppression a réussi, false sinon
     */
    public static boolean deletePropriete(int idProprietaire, int idVehicule) {

    }
}
