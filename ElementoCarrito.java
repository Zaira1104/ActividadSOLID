public class ElementoCarrito {
    private Producto producto;
    private int cantidad;

    public ElementoCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
    public double calcularSubtotal() { return producto.getPrecioBase() * cantidad; }
}