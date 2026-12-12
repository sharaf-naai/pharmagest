package pharmacie.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public final class PasswordUtil {
    private PasswordUtil() {
    }

    public static String hacher(String motDePasse) {
        try {
            // on ne garde jamais le mot de passe en clair, seulement son SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] empreinte = md.digest(motDePasse.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(empreinte);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algorithme SHA-256 indisponible", e);
        }
    }
}
