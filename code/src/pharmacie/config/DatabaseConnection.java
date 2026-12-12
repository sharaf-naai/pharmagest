package pharmacie.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import pharmacie.util.DAOException;

public final class DatabaseConnection {
    private static final String FICHIER = "db.properties";

    private static Properties parametres;

    private DatabaseConnection() {
    }

    // une nouvelle connexion a chaque appel (a fermer avec try-with-resources)
    public static Connection getConnection() throws DAOException {
        Properties p = chargerParametres();
        try {
            return DriverManager.getConnection(p.getProperty("db.url"),
                    p.getProperty("db.user"), p.getProperty("db.password"));
        } catch (SQLException e) {
            throw new DAOException("Connexion à MySQL impossible : " + e.getMessage()
                    + "\nVérifiez que MySQL est démarré et que le mot de passe de " + FICHIER + " est correct.", e);
        }
    }

    private static synchronized Properties chargerParametres() throws DAOException {
        if (parametres == null) {
            Path fichier = trouverFichier();
            if (fichier == null) {
                throw new DAOException("Fichier " + FICHIER + " introuvable.\nCopiez " + FICHIER
                        + ".example en " + FICHIER + " (à côté de PharmaGest.exe) et indiquez votre mot de passe MySQL.",
                        null);
            }
            Properties p = new Properties();
            try (InputStream in = new FileInputStream(fichier.toFile())) {
                p.load(in);
            } catch (IOException e) {
                throw new DAOException("Fichier " + fichier + " illisible.", e);
            }
            if (p.getProperty("db.url") == null || p.getProperty("db.user") == null) {
                throw new DAOException("Fichier " + FICHIER + " incomplet (db.url, db.user, db.password).", null);
            }
            parametres = p;
        }
        return parametres;
    }

    private static Path trouverFichier() {
        List<Path> candidats = new ArrayList<>();
        candidats.add(Paths.get(FICHIER));

        String exe = System.getProperty("jpackage.app-path");
        if (exe != null) {
            Path dossier = Paths.get(exe).toAbsolutePath().getParent();
            if (dossier != null) {
                candidats.add(dossier.resolve(FICHIER));
            }
        }

        try {
            Path jar = Paths.get(DatabaseConnection.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            Path dossierJar = Files.isDirectory(jar) ? jar : jar.getParent();
            if (dossierJar != null) {
                candidats.add(dossierJar.resolve(FICHIER));
                if (dossierJar.getParent() != null) {
                    candidats.add(dossierJar.getParent().resolve(FICHIER));
                }
            }
        } catch (Exception e) {
            // dossier du .jar introuvable : on garde les autres chemins
        }
        for (Path c : candidats) {
            if (Files.isReadable(c)) {
                return c;
            }
        }
        return null;
    }
}
