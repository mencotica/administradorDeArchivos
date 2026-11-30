package menco.administrador;

import menco.administrador.folders.Folders;
import menco.administrador.util.ScannerUtil;
public class Main {

    public static void main(String[] args) {
        // instancias de los programas
        Folders folders = new Folders();

        // constantes de funcionamiento del programa.
        final int CREAR_CARPETA = 1;
        final int ESCOGER_CARPETA = 2;
        final int SALIR = 5;
        while (true) {
            System.out.println("""
                    1) crear carpeta de notas
                    2) elige donde guardar tus documentos
                    5) salir del programa""");
            int opcion = ScannerUtil.captarEntero("selecciona una opción");
            switch (opcion) {
                case CREAR_CARPETA -> {
                    folders.createFile(ScannerUtil.captarTexto("dale un nombre a tu carpeta "));
                }

                case ESCOGER_CARPETA -> {
                    folders.listarCarpetas();
                }

                case SALIR -> System.exit(0);
            }


        }

    }
}
