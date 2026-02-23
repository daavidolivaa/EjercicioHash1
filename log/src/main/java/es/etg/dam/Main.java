package es.etg.dam;
import es.etg.dam.UtilHash;

public class Main {

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.out.println("Uso: copiar <origen> <destino>");
            return;
        }

        String origen = args[0];
        String destino = args[1];

        // HASH origen
        String hashOrigen = UtilHash.calcularHashFichero(origen);
        System.out.println("Hash origen: " + hashOrigen);

        // Copia
        UtilFicheros.copiar(origen, destino);

        // HASH destino
        String hashDestino = UtilHash.calcularHashFichero(destino);
        System.out.println("Hash destino: " + hashDestino);

        // Comparación
        if (hashOrigen.equals(hashDestino)) {
            System.out.println("Copia correcta");
        } else {
            System.out.println("Copia corrupta");
        }
    }
}
