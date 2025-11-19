package dominio.precio;

public class LineaJovenStrategy implements PrecioStrategy {
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 1.05;
    }
}