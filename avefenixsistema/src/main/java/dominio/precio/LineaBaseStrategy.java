package dominio.precio;

public class LineaBaseStrategy implements PrecioStrategy {
	@Override
	public double calcularPrecio(double precioBase){
		// Línea base, sin recargo
		return precioBase;
	}  
}
