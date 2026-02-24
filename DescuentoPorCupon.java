public class DescuentoPorCupon implements IEstrategiaDescuento {
    private double porcentaje = 0.10; // 10%

    @Override
    public double aplicarDescuento(double total) { 
        return total * (1 - porcentaje); 
    }
}