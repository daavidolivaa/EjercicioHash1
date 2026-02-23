package es.etg.dam;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class UtilFicheros {

    public static void copiar(String origen, String destino) throws Exception {

        FileInputStream fis = new FileInputStream(origen);
        FileOutputStream fos = new FileOutputStream(destino);

        byte[] buffer = new byte[4096];
        int bytesLeidos;

        while ((bytesLeidos = fis.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesLeidos);
        }

        fis.close();
        fos.close();
    }
}
