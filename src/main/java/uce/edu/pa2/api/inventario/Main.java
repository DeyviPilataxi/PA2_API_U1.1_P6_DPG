package uce.edu.pa2.api.inventario;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(AppInventario.class, args);
    }

    public static class AppInventario implements QuarkusApplication {

        /*
         * @Inject
         * private InventarioService inventarioService;
         */
        @Inject
        private ClaseIntermedia claseIntermedia;

        @Inject
        private AmbitoDepent ambitoDepent;

        @Inject
        private AmbitoSingleton ambitoSingleton;

        @Inject
        private AmbitoAplicacion ambitoAplicacion;

        @Override
        public int run(String... args) {

            // Equipo laptop = new Equipo("PCSB 24", "UCE-FING-001", "Deyvi Pilataxi", 4);

            // this.inventarioService.procesarSalida(laptop);

            System.out.println("---------------Ambito Depent----------");
            System.out.println(this.ambitoDepent.incrementar());
            System.out.println(this.ambitoDepent.incrementar());
            System.out.println(this.ambitoDepent.incrementar());

            this.claseIntermedia.imprimirObjetoDepent();

            System.out.println("-----------Ambito singleton------------");
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());
            this.claseIntermedia.imprimirObjetoSingleton();

            System.out.println("---------------Ambito Aplicacion----------");
            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());

            this.claseIntermedia.imprimirObjetoAplicacion();

            return 0;

        }
    }
}