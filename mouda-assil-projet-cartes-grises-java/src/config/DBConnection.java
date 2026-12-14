package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;

/**
 * Connexion à la base de données
 * ------------------------------
 * Sécurité : l'adresse de la base, l'utilisateur et le mot de passe ne sont PAS écrits dans le code.
 * Ils sont lus dans le fichier « db.properties », placé à la racine du projet et exclu de GitHub
 * (voir .gitignore). Un modèle sans mot de passe est fourni : « db.properties.example ».
 */
public class DBConnection {

    /** Fichier de configuration (peut être remplacé au lancement avec -Ddb.config=autre_fichier) */
    private static final String FICHIER_CONFIG = System.getProperty("db.config", "db.properties");

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        try {
            // Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Affichage d'une alerte en pop-up
            JOptionPane.showMessageDialog(null, "Erreur : Le driver MySQL n'a pas pu être chargé.", "Erreur", JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException("Driver MySQL introuvable.", e);
        }

        // Lire les paramètres de connexion dans le fichier de configuration
        Properties config = new Properties();
        try (InputStream in = new FileInputStream(FICHIER_CONFIG)) {
            config.load(in);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur : fichier de configuration « " + FICHIER_CONFIG + " » introuvable.\n"
                    + "Copiez « db.properties.example » en « db.properties » et complétez-le.", "Erreur", JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException("Configuration de la base introuvable : " + FICHIER_CONFIG, e);
        }
        URL = config.getProperty("db.url");
        USER = config.getProperty("db.user");
        PASSWORD = config.getProperty("db.password", "");
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            // Affichage d'une alerte en pop-up
            JOptionPane.showMessageDialog(null, "Erreur : Impossible de se connecter à la base de données.\nVérifiez vos identifiants ou l'état du serveur MySQL.", "Erreur", JOptionPane.ERROR_MESSAGE);
            throw e;
        }
    }
}
