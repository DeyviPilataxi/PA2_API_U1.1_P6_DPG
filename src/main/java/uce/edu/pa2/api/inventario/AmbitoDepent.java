package uce.edu.pa2.api.inventario;

import jakarta.enterprise.context.Dependent;

@Dependent
public class AmbitoDepent {

    private int contador = 0;

    public int incrementar() {
        return contador++;
    }

}
