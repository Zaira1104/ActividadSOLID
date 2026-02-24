public class GestorOrdenes {
    private ICalculadorPrecios calculador;

    public GestorOrdenes(ICalculadorPrecios calculador) {
        this.calculador = calculador;
    }

    public void procesarCompra(CarritoCompras carrito) {
        double total = calculador.calcularTotal(carrito.getItems());
        System.out.println("Orden procesada. Total: $" + total);
    }
}