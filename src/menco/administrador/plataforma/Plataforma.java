package menco.administrador.plataforma;

import menco.administrador.archivos.textosplanos.TextoPlano;

import java.util.List;

public class Plataforma {

    TextoPlano textoPlano = new TextoPlano();

    private  List<TextoPlano> notas;

    public void agregarNotaTexto () {
        this.notas.add(textoPlano);
    }




}
