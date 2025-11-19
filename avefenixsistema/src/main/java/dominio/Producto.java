package dominio;

import dominio.precio.PrecioStrategy;
import dominio.precio.PrecioStrategyFactory;

public class Producto {

    private String sku;
    private String nombre;
    private String categoria;
    private String linea;
    private double precioBase;
    private int stock;
    private int umbralBajo;

    // Patrón Strategy
    private PrecioStrategy estrategiaPrecio;

    public Producto(String sku, String nombre, String categoria, String linea,
                    double precioBase, int stock, int umbralBajo) {
        this.sku = sku;
        this.nombre = nombre;
        this.categoria = categoria;
        this.linea = linea;
        this.precioBase = precioBase;
        this.stock = stock;
        this.umbralBajo = umbralBajo;
        this.estrategiaPrecio = PrecioStrategyFactory.fromLinea(linea);
    }

    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getLinea() { return linea; }
    public double getPrecioBase() { return precioBase; }
    public int getStock() { return stock; }
    public int getUmbralBajo() { return umbralBajo; }

    public void setStock(int stock) { this.stock = stock; }

    public double precioFinal() {
        return estrategiaPrecio.calcularPrecio(precioBase);
    }

    public boolean stockBajo() {
        return stock <= umbralBajo;
    }
}
