package dominio.precio;

public class LineaAntiageStrategy implements PrecioStrategy {

    @Override
    public double calcularPrecio(double precioBase) {
        //20% de recargo
    return precioBase * 1.20;
    }
}