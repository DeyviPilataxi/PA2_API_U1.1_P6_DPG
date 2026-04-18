package uce.edu.pa2.api.inventario;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RegistroAuditoria {

    public void log(String detalle) {
        System.out.println("[AUDITORIA UCE]: " + detalle);
        System.out.println("Estado: se resgistro correctamente");

    }
}
