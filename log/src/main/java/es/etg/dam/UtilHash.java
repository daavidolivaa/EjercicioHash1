package es.etg.dam;

import java.io.FileInputStream;
import java.security.MessageDigest;

public class UtilHash {

    public static String calcularHashFichero(String ruta) throws Exception {

        MessageDigest md = MessageDigest.getInstance("SHA-256");

        FileInputStream fis = new FileInputStream(ruta);
        byte[] buffer = new byte[4096];
        int bytesLeidos;

        while ((bytesLeidos = fis.read(buffer)) != -1) {
            md.update(buffer, 0, bytesLeidos);
        }

        fis.close();

        byte[] hash = md.digest();
        return bytesToHex(hash);
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hex = new StringBuilder();

        for (byte b : hash) {
            String h = Integer.toHexString(0xff & b);
            if (h.length() == 1) hex.append('0');
            hex.append(h);
        }

        return hex.toString();
    }
}
