package modelo;

import java.time.LocalDateTime;

public final class Movimiento {
    private final String tipo;
    private final String codigoProducto;
    private final int cantidad;
    private final LocalDateTime fecha;

    public Movimiento(String tipo, String codigoProducto, int cantidad) {
        this.tipo = tipo;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.fecha = LocalDateTime.now();
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return tipo + " | " + codigoProducto + " | Cant: " + cantidad + " | " + fecha;
    }
}