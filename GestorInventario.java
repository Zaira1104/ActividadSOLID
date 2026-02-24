public class GestorInventario {
    
    public boolean verificarDisponibilidad(int productoId, int cantidad) {
        // Aquí iría la consulta a una base de datos. 
        // Por ahora, simulamos que siempre hay stock.
        System.out.println("Verificando stock para el producto ID: " + productoId);
        return true; 
    }

    public void actualizarStock(int productoId, int cantidad) {
        System.out.println("Stock actualizado: se restaron " + cantidad + " unidades.");
    }
}