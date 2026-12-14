package views;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTable;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * Outils de sécurité pour les vues
 * --------------------------------
 * Regroupe les contrôles réutilisés par plusieurs fenêtres :
 * 1. la conversion STRICTE d'une date saisie au format JJ/MM/AAAA ;
 * 2. la désactivation du HTML dans les composants Swing qui affichent des données saisies.
 */
public final class SecuriteVue {

    /** Plage d'années acceptée pour une date de propriété */
    public static final int ANNEE_MIN = 1900;
    public static final int ANNEE_MAX = 2100;

    /** Format attendu : exactement 2 chiffres / 2 chiffres / 4 chiffres, rien avant ni après */
    private static final String MOTIF_DATE = "\\d{2}/\\d{2}/\\d{4}";

    private SecuriteVue() { } // classe utilitaire : on ne crée pas d'objet SecuriteVue

    /**
     * Convertit une saisie JJ/MM/AAAA en java.sql.Date, en refusant toute saisie douteuse.
     * Trois contrôles successifs :
     * 1. le FORMAT exact (expression régulière) : refuse "01/01/24", "01/01/2024abc", "2024-01-01" ;
     * 2. une DATE RÉELLE (setLenient(false)) : refuse "31/02/2024", "32/13/2024" ;
     * 3. une ANNÉE RÉALISTE (entre 1900 et 2100) : refuse "01/01/0001".
     *
     * @param saisie texte tapé par l'utilisateur
     * @return la date au format SQL
     * @throws ParseException si l'un des trois contrôles échoue
     */
    public static java.sql.Date convertirDate(String saisie) throws ParseException {
        String texte = (saisie == null) ? "" : saisie.trim();

        // 1. Format exact
        if (!texte.matches(MOTIF_DATE)) {
            throw new ParseException("Format attendu : JJ/MM/AAAA", 0);
        }

        // 2. Date réelle (le 31/02 n'existe pas)
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        java.util.Date date = sdf.parse(texte);

        // 3. Année réaliste
        int annee = Integer.parseInt(texte.substring(6));
        if (annee < ANNEE_MIN || annee > ANNEE_MAX) {
            throw new ParseException("Année hors limites", 6);
        }

        return new java.sql.Date(date.getTime());
    }

    /**
     * Empêche Swing d'interpréter du HTML dans les cellules d'un tableau.
     * Par défaut, un texte commençant par "<html>" est mis en forme (gras, couleurs, images...) :
     * une donnée saisie pourrait donc modifier l'affichage. Avec "html.disable", le texte est affiché tel quel.
     */
    public static void desactiverHtml(JTable table) {
        desactiverHtml(table.getDefaultRenderer(Object.class));
        desactiverHtml(table.getDefaultRenderer(String.class));
    }

    /** Même protection pour une liste déroulante (le renderer affiche chaque élément) */
    public static void desactiverHtml(JComboBox<?> liste) {
        desactiverHtml(liste.getRenderer());
    }

    private static void desactiverHtml(Object composant) {
        if (composant instanceof JComponent) {
            ((JComponent) composant).putClientProperty("html.disable", Boolean.TRUE);
        }
    }
}
