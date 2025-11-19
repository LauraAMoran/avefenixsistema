package util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ArchivoCSV {

    public static void exportar(String nombreArchivo, List<String[]> filas) {
        try (FileWriter fw = new FileWriter(nombreArchivo)) {
            for (String[] fila : filas) {
                fw.write(String.join(";", fila));
                fw.write("\n");
            }
            fw.flush();
        } catch (IOException e) {
            throw new RuntimeException("Error exportando CSV: " + e.getMessage(), e);
        }
    }
}
