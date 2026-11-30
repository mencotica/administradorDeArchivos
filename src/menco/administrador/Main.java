package menco.administrador;

import menco.administrador.archivos.TextoPlano;
import menco.administrador.folders.Folders;
import menco.administrador.util.RutaUtil;
import menco.administrador.util.ScannerUtil;

import java.io.File;

public class Main {

    public static void main(String[] args) {
        // ruta de los archivos
        File rutaArchivos = RutaUtil.rutaArchivos();

        // instancias de los programas
        Folders folders = new Folders();
        TextoPlano textoPlano = new TextoPlano();

        // constantes de funcionamiento del programa.
        final int CREAR_CARPETA = 1;
        final int ESCOGER_CARPETA = 2;
        final int SALIR = 3;

        // constatntes de administracion de archivos.
        final int CREAR_TEXTO_PLANO = 1;
        final int SALIR_DE_ARCHIVOS = 2;

        // utilidades

        while (true) {
            System.out.println("""
                    1) crear carpeta de notas
                    2) elige donde guardar tus documentos
                    3) salir del programa""");
            var opcion = ScannerUtil.captarEntero("seleciona una opcion");
            switch (opcion) {

                case CREAR_CARPETA -> {
                    folders.createFile(ScannerUtil.captarTexto("dale un nombre a tu carpeta "));
                }

                case ESCOGER_CARPETA -> {

                    rutaArchivos = folders.listarCarpetas();

                    if (rutaArchivos != null) {
                        boolean segundaFase = true;
                        try {
                            while (segundaFase) {
                                System.out.println("""
                                        Es hora de crear tus archivos
                                        
                                        1) crea un blog de notas
                                        2) salir de la creacion de los archivos""");
                                switch (ScannerUtil.captarEntero("seleciona una opcion")) {

                                    case CREAR_TEXTO_PLANO ->
                                            textoPlano.crearHoja(ScannerUtil.captarTexto("dale un nombre a tu archivo"), rutaArchivos);

                                    case SALIR_DE_ARCHIVOS -> segundaFase = false;

                                    default -> System.out.println("opcion no valida");
                                }

                            }
                        } catch (Exception e){
                            System.out.println(e.getMessage());
                        }
                    }
                }

                case SALIR -> System.exit(0);

                default -> System.out.println("opcion no valida");
            }


        }

    }
}
