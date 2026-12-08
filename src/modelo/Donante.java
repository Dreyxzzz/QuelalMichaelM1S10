package modelo;

public class Donante {
    private String identificacion;
    private String nombre;
    private String tipo;

    public Donante(String identificacion, String nombre) {
        this(identificacion, nombre, "Persona Natural");
    }

    public Donante(String identificacion, String nombre, String tipo) {
        this.identificacion = identificacion;
        setNombre(nombre);
        this.tipo = tipo;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return nombre + " - " + identificacion + " (" + tipo + ")";
    }
}
