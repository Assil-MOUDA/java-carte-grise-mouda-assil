package controllers;

import models.Propriete;
import java.sql.Date;
import java.util.List;

/**
 * Contrôleur pour gérer les propriétés de véhicules par les propriétaires
 * ----------------------------------------------------------------------
 * Objectifs pédagogiques BTS SIO :
 * 1. Comprendre le rôle d'un "Controller" dans le pattern MVC :
 *    - Intermédiaire entre la vue et le modèle.
 * 2. Gérer les relations entre objets (Posséder : lien entre Propriétaire et Véhicule).
 * 3. Savoir créer, modifier, supprimer et récupérer des données via le contrôleur.
 * 4. Manipulation des dates en Java (java.sql.Date) pour gérer les périodes de propriétés.
 */
public class ProprieteController {

    /**
     * Récupérer toutes les propriétés
     * @return liste de toutes les propriétés
     */
    public List<Propriete> fetchAllProprietes() {
        return Propriete.getAllProprietes();
    }

    /**
     * Ajouter une propriétés
     * @param idProprietaire identifiant du propriétaire
     * @param idVehicule identifiant du véhicule
     * @param dateDebut date de début de propriétés
     * @param dateFin date de fin de propriétés
     * @return true si l'ajout a réussi, false sinon
     */
    public boolean createPropriete(int idProprietaire, int idVehicule, Date dateDebut, Date dateFin) {
        return Propriete.addPropriete(idProprietaire, idVehicule, dateDebut, dateFin);
    }

    /**
     * Modifier une propriétés existante
     * @param idProprietaire identifiant du propriétaire
     * @param idVehicule identifiant du véhicule
     * @param dateDebut nouvelle date de début
     * @param dateFin nouvelle date de fin
     * @return true si la modification a réussi, false sinon
     */
    public boolean modifyPropriete(int idProprietaire, int idVehicule, Date dateDebut, Date dateFin) {
        return Propriete.updatePropriete(idProprietaire, idVehicule, dateDebut, dateFin);
    }

    /**
     * Supprimer une propriétés
     * @param idProprietaire identifiant du propriétaire
     * @param idVehicule identifiant du véhicule
     * @return true si la suppression a réussi, false sinon
     */
    public boolean removePropriete(int idProprietaire, int idVehicule) {
        return Propriete.deletePropriete(idProprietaire, idVehicule);
    }
}
