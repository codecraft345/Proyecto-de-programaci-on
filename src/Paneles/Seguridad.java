package Paneles;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/** Utilidades de seguridad: las contraseñas nunca se guardan ni se comparan en texto plano. */
final class Seguridad {

    /** Devuelve el SHA-256 en hexadecimal minúscula (64 caracteres), igual que SHA2(clave, 256) en MySQL. */
    static String sha256(char[] clave) {
        try {
            byte[] bytes = new String(clave).getBytes(StandardCharsets.UTF_8);
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(bytes);
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private Seguridad() {}
}
