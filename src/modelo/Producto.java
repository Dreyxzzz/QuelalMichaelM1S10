package modelo;

import java.time.LocalDate;

public class Producto {
    private static int contadorProductos = 0;
    private String codigo;
    private String nombre;
    private LocalDate fechaCaducidad;

    public Producto(String codigo, String nombre) {
        this(codigo, nombre, null);
    }

    public Producto(String codigo, String nombre, LocalDate fechaCaducidad) {
        this.codigo = codigo;
        setNombre(nombre);
        this.fechaCaducidad = fechaCaducidad;
        contadorProductos++;
    }

    public static int getContadorProductos() {
        return contadorProductos;
    }

    public String getCodigo() {
        return codigo;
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

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean estaCaducado() {
        if (fechaCaducidad == null) {
            return false;
        }
        return fechaCaducidad.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + fechaCaducidad + ")";
    }
}