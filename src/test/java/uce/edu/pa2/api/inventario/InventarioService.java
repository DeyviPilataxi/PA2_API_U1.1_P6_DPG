package uce.edu.pa2.api.inventario;

import jakarta.inject.Inject;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {

    @Inject
    private RegistroAuditoria auditor;

    public void procesarSalida(Equipo equipo) {
        System.out.println("--- PROCESANDO SALIDA DE INVENTARIO ---");
        System.out.println("Equipo: " + equipo.getNombre() + " (" + equipo.getCodigo() + ")");
        System.out.println("Asignado a: " + equipo.getEstudiante());

        auditor.log("Salida de " + equipo.getNombre() + " por " + equipo.getHorasPrestamo() + " horas.");

    }
}
