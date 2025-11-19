package dominio.precio;

public class LineaAcneStrategy implements PrecioStrategy {
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 1.10;
    }
}