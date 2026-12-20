package menco.administrador.folders;

import menco.administrador.util.RutaUtil;
import menco.administrador.util.ScannerUtil;

import java.io.File;
import java.nio.file.Files;


public class Folders {
    public void createFile (String nameFile) {
        // se debe cambiar ruta para que siempre escoja la misma carpeta sin importar el sistema operativo
        try {
            File carpeta = new File(RutaUtil.getRutaBibliotecaFile() + File.separator + nameFile);
            if (!carpeta.exists()) {
                carpeta.mkdir();
            } else {
                System.out.println("la carpeta ya existe");
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void listarCarpetasPrint () {
        File carpetas = new File (RutaUtil.getRutaBibliotecaFile().toURI());

        File [] folders = carpetas.listFiles(File::isDirectory);
        int index = 0;
        for (File f: folders){
            System.out.println(index + ") " + f.getName());
            index++;
        }
    }

    public File listarCarpetas () {



        listarCarpetasPrint();
        String nameFolder = null;
        File directory = new File (RutaUtil.getRutaBibliotecaFile().toURI());

        File [] folders = directory.listFiles(File::isDirectory);
        boolean condicion = false;


        if (folders.length == 0){
            System.out.println("todavia no has creado carpetas de trabajo \n crea una para usar esta opcion");
            File routerFileFlaw = null;
            return routerFileFlaw;
        }

        try {

            while (!condicion) {

                var folder = ScannerUtil.captarEntero("selecciona la capeta");
                if (folder >= folders.length || folder < 0) {
                    System.out.println("opcion no valida, vuelve a intentar");
                    continue;
                }
                nameFolder = folders[folder].getName();
                condicion = true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        File routerFile = new File(RutaUtil.getRutaBibliotecaFile() + File.separator + nameFolder);
        return routerFile;
    }

    // pediente a continuar en produccion
//    public void printArchivos (){
//        Files archivos = new File();
//    }

}
