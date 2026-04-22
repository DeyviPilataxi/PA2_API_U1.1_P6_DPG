package uce.edu.pa2.api.inventario;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermedia {

    @Inject
    private AmbitoDepent ambitoDepent;

    @Inject
    private AmbitoSingleton ambitoSingleton;

    @Inject
    private AmbitoAplicacion ambitoAplicacion;

    public void imprimirObjetoDepent() {
        System.out.println(this.ambitoDepent);
        System.out.println(this.ambitoDepent.incrementar());

    }

    public void imprimirObjetoAplicacion() {
        System.out.println(this.ambitoAplicacion);
        System.out.println(this.ambitoAplicacion.incrementar());
    }

    public void imprimirObjetoSingleton() {
        System.out.println(this.ambitoSingleton);
        System.out.println(this.ambitoSingleton.incrementar());
    }

}
