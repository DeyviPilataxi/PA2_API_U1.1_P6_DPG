package uce.edu.pa2.api.inventario;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String... args) {
        Quarkus.run(AppInventario.class, args);
    }

    public static class AppInventario implements QuarkusApplication {

        @Inject
        private InventarioService inventarioService;

        @Override
        public int run(String... args) {

            Equipo laptop = new Equipo("PCSB 24", "UCE-FING-001", "Deyvi Pilataxi", 4);

            this.inventarioService.procesarSalida(laptop);

            return 0;

        }
    }
}
