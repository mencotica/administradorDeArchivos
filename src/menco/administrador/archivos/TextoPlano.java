package menco.administrador.archivos;

import menco.administrador.util.RutaUtil;

import java.io.File;

public class TextoPlano {

    private RutaUtil rutaUtil;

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
}
