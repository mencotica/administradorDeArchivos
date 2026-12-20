package menco.administrador.util;

import menco.administrador.plataforma.Plataforma;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LectorUtil {

    public static String nombreDelArchivo = RutaUtil.getRutaBibliotecaFile().getName();

    public static final String SEPARADOR = "|";

    public static List<Plataforma> leerTextoPlano(String archivo) {

        List<Plataforma> notas = new ArrayList<>();

        try {

            List<String> lineas = Files.readAllLines(Paths.get(archivo));

            lineas.forEach(linea -> {
                String[] datos = linea.split("\\" + SEPARADOR);

                if (datos.length == 2) {
                    String textoLinea = datos[0];
                    LocalDateTime fecha = LocalDateTime.parse(datos[1]);


                }


            });

        } catch (Exception e) {
            System.out.println("Error al leer texto: " + e.getMessage());
        }

        return notas;
    }
}
