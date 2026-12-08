package modelo;

public class CuentaStock {
    private Producto producto;
    private int cantidad;

    public CuentaStock(Producto producto, int cantidadInicial) {
        if (cantidadInicial < 0) {
            throw new IllegalArgumentException("Stock inicial negativo");
        }
        this.producto = producto;
        this.cantidad = cantidadInicial;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void ingresar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto debe ser positivo");
        }
        cantidad += monto;
    }

    public void despachar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto debe ser positivo");
        }
        if (producto.estaCaducado()) {
            throw new IllegalStateException("Producto caducado");
        }
        if (monto > cantidad) {
            throw new IllegalStateException("Stock insuficiente");
        }
        cantidad -= monto;
    }

    @Override
    public String toString() {
        return producto.toString() + " | Stock: " + cantidad;
    }
}