package uce.edu.pa2.api.inventario;

public class Equipo {

    private String nombre;
    private String codigo;
    private String Estudiante;
    private int horasPrestamo;

    public Equipo() {

    }

    public Equipo(String nombre, String codigo, String estudiante, int horasPrestamo) {
        this.nombre = nombre;
        this.codigo = codigo;
        Estudiante = estudiante;
        this.horasPrestamo = horasPrestamo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEstudiante() {
        return Estudiante;
    }

    public void setEstudiante(String estudiante) {
        Estudiante = estudiante;
    }

    public int getHorasPrestamo() {
        return horasPrestamo;
    }

    public void setHorasPrestamo(int horasPrestamo) {
        this.horasPrestamo = horasPrestamo;
    }

}
