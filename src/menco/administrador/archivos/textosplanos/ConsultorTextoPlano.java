package menco.administrador.archivos.textosplanos;

import menco.administrador.plataforma.Plataforma;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConsultorTextoPlano {

    private String escritura;
    private String nombreDelArchivo;
    private LocalDateTime fechaDeEscritura;

    private final String SEPARADOR = "|";


    public ConsultorTextoPlano(String escritura,File nombreDelArchivo ,LocalDateTime fechaDeEscritura) {
        this.escritura = escritura;
        inicializador(nombreDelArchivo);
        this.fechaDeEscritura = fechaDeEscritura;
    }

    public void inicializador(File nombreDelArchivo) {
        this.nombreDelArchivo = nombreDelArchivo.getName();
    }

    public String getEscritura() {
        return escritura;
    }

    public LocalDateTime getFechaDeEscritura() {
        return fechaDeEscritura;
    }

    public String getNombreDelArchivo() {
        return nombreDelArchivo;
    }
}
