public class Producto {
    private int id;
    private String nombre;
    private double precioBase;

    public Producto(int id, String nombre, double precioBase) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    public double getPrecioBase() { return precioBase; }
    public String getNombre() { return nombre; }
}

