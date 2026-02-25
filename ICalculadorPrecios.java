import java.util.List;

public interface ICalculadorPrecios {
    // Corregido: cambiamos 'int' por 'List'
    double calcularTotal(List<ElementoCarrito> items);
}