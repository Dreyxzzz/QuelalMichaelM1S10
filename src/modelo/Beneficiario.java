package modelo;

public class Beneficiario {
    private String cedula;
    private String nombre;
    private int integrantes;

    public Beneficiario(String cedula, String nombre, int integrantes) {
        if (cedula == null || cedula.length() != 10) {
            throw new IllegalArgumentException("Cedula invalida");
        }
        this.cedula = cedula;
        setNombre(nombre);
        this.integrantes = integrantes;
    }

    public String getCedulaEnmascarada() {
        return cedula.substring(0, 2) + "******" + cedula.substring(8);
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

    public int getIntegrantes() {
        return integrantes;
    }

    void actualizarIntegrantes(int nuevosIntegrantes) {
        if (nuevosIntegrantes > 0) {
            this.integrantes = nuevosIntegrantes;
        }
    }

    @Override
    public String toString() {
        return nombre + " | CI: " + getCedulaEnmascarada() + " | Integrantes: " + integrantes;
    }
}