import java.util.List;

public class CalculadorEstandar implements ICalculadorPrecios {
    @Override
    public double calcularTotal(List<ElementoCarrito> items) {
        double total = 0;
        for (ElementoCarrito item : items) {
            total += item.calcularSubtotal();
        }
        return total;
    }
}