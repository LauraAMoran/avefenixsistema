package dominio.precio;

public class PrecioStrategyFactory {

    public static PrecioStrategy fromLinea(String linea) {
        if (linea == null) {
            return new LineaBaseStrategy();
        }
        switch (linea.toUpperCase()) {
        	case "ANTIAGE": new LineaAntiageStrategy();
        	case "JOVEN": new LineaJovenStrategy();
        	case "ACNE": new LineaAcneStrategy();
        	default: return new LineaBaseStrategy();
        }
    }
}