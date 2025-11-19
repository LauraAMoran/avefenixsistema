package dominio;

public class Venta {

    private int id;
    private String sku;
    private int clienteId;
    private int cantidad;
    private String canal;
    private double total;

    public Venta(String sku, int clienteId, int cantidad, String canal, double total) {
        this.sku = sku;
        this.clienteId = clienteId;
        this.cantidad = cantidad;
        this.canal = canal;
        this.total = total;
    }

    public Venta(int id, String sku, int clienteId, int cantidad, String canal, double total) {
        this.id = id;
        this.sku = sku;
        this.clienteId = clienteId;
        this.cantidad = cantidad;
        this.canal = canal;
        this.total = total;
    }

    public int getId() { return id; }
    public String getSku() { return sku; }
    public int getClienteId() { return clienteId; }
    public int getCantidad() { return cantidad; }
    public String getCanal() { return canal; }
    public double getTotal() { return total; }
}

