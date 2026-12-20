package menco.administrador.archivos.textosplanos;

import menco.administrador.plataforma.Plataforma;
import menco.administrador.util.RutaUtil;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TextoPlano {

    private RutaUtil rutaUtil;

    // separador del texto plano
    public final String SEPARADOR = "|";

    //instancia de plataforma
    //Plataforma plataforma = new Plataforma();

    public void crearHoja(String texto, File carpeta) {

        if (carpeta != null) {
            try {
                File hoja = new File(carpeta, texto + ".txt");
                hoja.createNewFile();
                System.out.println("hoja creada con éxito: " + texto);

            } catch (Exception e) {
                throw new RuntimeException(e.getMessage() + " Error al crear hoja de notas");
            }
        }
    }

    public void escribirTexto(String texto, String archivo) {
        String linea = String.join(SEPARADOR, texto,
                LocalDateTime.now().toString());

        try {
            Files.writeString(Paths.get(archivo),
                    linea + System.lineSeparator(),
                    StandardOpenOption.APPEND
            );

            System.out.println("texto escrito: " + linea);
        } catch (IOException e) {
            System.out.println("Error al escribir texto: " + e.getMessage());
        }
    }



    public void setRutaUtil(RutaUtil rutaUtil) {
        this.rutaUtil = rutaUtil;
    }

}
