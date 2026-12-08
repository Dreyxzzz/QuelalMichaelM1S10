package servicio;

import java.util.Arrays;
import modelo.CuentaStock;
import modelo.Movimiento;
import modelo.Producto;

public class Bodega {
    private String nombre;
    private CuentaStock[] cuentas;
    private int totalCuentas;
    private Movimiento[] historial;
    private int totalMovimientos;

    public Bodega(String nombre, int capacidad) {
        this.nombre = nombre;
        this.cuentas = new CuentaStock[capacidad];
        this.totalCuentas = 0;
        this.historial = new Movimiento[100];
        this.totalMovimientos = 0;
    }

    public void registrarProducto(Producto p, int stockInicial) {
        if (totalCuentas < cuentas.length) {
            cuentas[totalCuentas] = new CuentaStock(p, stockInicial);
            totalCuentas++;
            historial[totalMovimientos++] = new Movimiento("INGRESO", p.getCodigo(), stockInicial);
        }
    }

    public void ingresarStock(String codigo, int monto) {
        CuentaStock c = buscar(codigo);
        if (c != null) {
            c.ingresar(monto);
            historial[totalMovimientos++] = new Movimiento("INGRESO", codigo, monto);
        }
    }

    public void despacharStock(String codigo, int monto) {
        CuentaStock c = buscar(codigo);
        if (c != null) {
            c.despachar(monto);
            historial[totalMovimientos++] = new Movimiento("DESPACHO", codigo, monto);
        }
    }

    private CuentaStock buscar(String codigo) {
        for (int i = 0; i < totalCuentas; i++) {
            if (cuentas[i].getProducto().getCodigo().equals(codigo)) {
                return cuentas[i];
            }
        }
        return null;
    }

    public Movimiento[] getHistorial() {
        return Arrays.copyOf(historial, totalMovimientos);
    }

    public void listarInventario() {
        for (int i = 0; i < totalCuentas; i++) {
            System.out.println(cuentas[i]);
        }
    }
}