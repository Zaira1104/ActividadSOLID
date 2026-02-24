import java.util.ArrayList;
import java.util.List;

/**
 * Registro histórico de todas las ventas realizadas.
 */
public class HistorialOrdenes {
    private List<String> registros = new ArrayList<>();

    public void guardarOrden(int clienteId, double total) {
        String registro = "Cliente: " + clienteId + " - Total: $" + total;
        registros.add(registro);
        System.out.println("Orden archivada en el historial.");
    }

    public void mostrarHistorial() {
        System.out.println("--- HISTORIAL DE VENTAS ---");
        for (String r : registros) {
            System.out.println(r);
        }
    }
}