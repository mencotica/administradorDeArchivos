package menco.administrador.util;

import java.io.File;


public class RutaUtil {


    private static String rutaDondeEstoy = System.getProperty("user.dir"); // busca la ruta donde se encuentra el programa
    private static String rutaBibliotecaString = rutaArchivos().getAbsolutePath();
    private static File rutaBibliotecaFile = rutaArchivos();
    private static String nombreArchivo;

    public static File rutaArchivos() {
        String rutaArchivos = rutaDondeEstoy + File.separator + "biblioteca";
        File ruta = new File(rutaArchivos);

        try {

            if (!ruta.exists()) {
                ruta.mkdir();
            }

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }

        return ruta;

    }



    public static void setNombreArchivo(String nombreArchivo, String extension) {
        String nombreDelArchivo = null;

        nombreArchivo = nombreArchivo.trim();

        if (!extension.startsWith(".")) {
            extension = "." + extension;
        }

        nombreDelArchivo = nombreArchivo + extension;

        RutaUtil.nombreArchivo = nombreDelArchivo;
    }

    public static String getRutaBibliotecaString() {
        return rutaBibliotecaString;
    }

    public static File getRutaBibliotecaFile () {
        return rutaBibliotecaFile;
    }

    public static String getRutaDondeEstoy() {
        return rutaDondeEstoy;
    }
}
