import java.util.*;
public class CarritoCompras {
    private List<ElementoCarrito> items = new ArrayList<>();
    
    public void agregarItem(ElementoCarrito item) { items.add(item); }
    public List<ElementoCarrito> getItems() { return items; }
    public void limpiar() { items.clear(); }
}