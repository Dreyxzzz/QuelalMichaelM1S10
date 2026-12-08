import java.time.LocalDate;
import modelo.Beneficiario;
import modelo.Donante;
import modelo.Movimiento;
import modelo.Producto;
import servicio.Bodega;

public class App {
    public static void main(String[] args) {
        Bodega bodega = new Bodega("Una Familia de Familias", 5);
        Donante donante = new Donante("1790012345001", "Supermercados Quito", "Empresa");
        System.out.println(donante);

        Producto p1 = new Producto("P01", "Arroz", LocalDate.of(2027, 6, 15));
        Producto p2 = new Producto("P02", "Leche", LocalDate.of(2025, 1, 10));
        Producto p3 = new Producto("P03", "Kit Aseo", null);

        bodega.registrarProducto(p1, 20);
        bodega.registrarProducto(p2, 10);
        bodega.registrarProducto(p3, 8);
        bodega.listarInventario();

        try {
            bodega.despacharStock("P01", 5);
            System.out.println("Despacho normal OK");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            bodega.despacharStock("P03", 8);
            System.out.println("Despacho limite OK");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            bodega.despacharStock("P01", 50);
        } catch (Exception e) {
            System.out.println("Error exceso: " + e.getMessage());
        }

        try {
            bodega.ingresarStock("P01", -5);
        } catch (Exception e) {
            System.out.println("Error negativo: " + e.getMessage());
        }

        try {
            bodega.despacharStock("P02", 2);
        } catch (Exception e) {
            System.out.println("Error caducado: " + e.getMessage());
        }

        Beneficiario ben = new Beneficiario("1723456789", "Maria Lopez", 4);
        System.out.println(ben);

        Movimiento[] copia = bodega.getHistorial();
        copia[0] = null;
        System.out.println("Historial interno intacto: " + bodega.getHistorial()[0]);
    }
}