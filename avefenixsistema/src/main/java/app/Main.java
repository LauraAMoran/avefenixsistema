package app;

import dominio.Cliente;
import dominio.Producto;
import dominio.Venta;
import infra.ClienteRepo;
import infra.ClienteRepoMySQL;
import infra.ProductoRepo;
import infra.ProductoRepoMySQL;
import infra.VentaRepo;
import infra.VentaRepoMySQL;
import util.ArchivoCSV;
import util.BufferEventos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final ProductoRepo productoRepo = new ProductoRepoMySQL();
    private static final ClienteRepo clienteRepo = new ClienteRepoMySQL();
    private static final VentaRepo ventaRepo = new VentaRepoMySQL();
    private static final BufferEventos buffer = new BufferEventos(10);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Sistema Ave Fénix ===");
            System.out.println("1) Registrar producto");
            System.out.println("2) Listar productos");
            System.out.println("3) Registrar cliente");
            System.out.println("4) Listar clientes");
            System.out.println("5) Registrar venta");
            System.out.println("6) Listar ventas");
            System.out.println("7) Mostrar productos con bajo stock");
            System.out.println("8) Exportar productos con bajo stock a CSV");
            System.out.println("9) Ver últimos eventos");
            System.out.println("10) Modificar cliente");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine();
            switch (op) {
            case "1" -> registrarProducto();
            case "2" -> listarProductos();
            case "3" -> registrarCliente();
            case "4" -> listarClientes();
            case "5" -> registrarVenta();
            case "6" -> listarVentas();
            case "7" -> mostrarBajoStock();
            case "8" -> exportarBajoStock();
            case "9" -> verEventos();
            case "10" -> modificarCliente();
            case "0" -> { System.out.println("Saliendo..."); return; }
            default -> System.out.println("Opción inválida");
        }
        }
    }

    private static void registrarProducto() {
        try {
            System.out.print("SKU: ");
            String sku = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Categoría: ");
            String categoria = sc.nextLine();
            System.out.print("Línea (JOVEN/HIDRATANTE/ANTIAGE/ACNE/etc.): ");
            String linea = sc.nextLine();
            System.out.print("Precio base: ");
            double precio = Double.parseDouble(sc.nextLine());
            System.out.print("Stock inicial: ");
            int stock = Integer.parseInt(sc.nextLine());
            System.out.print("Umbral de bajo stock: ");
            int umbral = Integer.parseInt(sc.nextLine());

            Producto p = new Producto(sku, nombre, categoria, linea, precio, stock, umbral);
            productoRepo.guardar(p);
            System.out.println("Producto registrado. Precio final: " + p.precioFinal());
            buffer.agregar("Alta producto " + sku);
        } catch (Exception e) {
            System.out.println("Error al registrar producto: " + e.getMessage());
        }
    }

    private static void listarProductos() {
        try {
            List<Producto> lista = productoRepo.listar();
            if (lista.isEmpty()) {
                System.out.println("No hay productos registrados.");
            } else {
                System.out.println("SKU | Nombre | Línea | Precio base | Precio final | Stock");
                for (Producto p : lista) {
                    System.out.printf("%s | %s | %s | %.2f | %.2f | %d%n",
                            p.getSku(), p.getNombre(), p.getLinea(),
                            p.getPrecioBase(), p.precioFinal(), p.getStock());
                }
            }
            buffer.agregar("Listar productos (" + lista.size() + ")");
        } catch (Exception e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
    }

    private static void registrarCliente() {
        try {
            System.out.print("DNI: ");
            String dni = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Contacto: ");
            String contacto = sc.nextLine();

            Cliente c = new Cliente(dni, nombre, contacto);
            clienteRepo.guardar(c);
            System.out.println("Cliente registrado con ID: " + c.getId());
            buffer.agregar("Alta cliente " + c.getId());
        } catch (Exception e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
        }
    }

    private static void listarClientes() {
        try {
            List<Cliente> lista = clienteRepo.listar();
            if (lista.isEmpty()) {
                System.out.println("No hay clientes registrados.");
            } else {
                System.out.println("ID | DNI | Nombre | Contacto");
                for (Cliente c : lista) {
                    System.out.printf("%d | %s | %s | %s%n",
                            c.getId(), c.getDni(), c.getNombre(), c.getContacto());
                }
            }
            buffer.agregar("Listar clientes");
        } catch (Exception e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
    }

    private static void registrarVenta() {
        try {
            System.out.print("SKU del producto: ");
            String sku = sc.nextLine();
            Optional<Producto> opProd = productoRepo.buscarPorSku(sku);
            if (!opProd.isPresent()) {
                System.out.println("No existe un producto con ese SKU.");
                return;
            }
            Producto p = opProd.get();

            System.out.print("ID del cliente: ");
            int clienteId = Integer.parseInt(sc.nextLine());

            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(sc.nextLine());

            if (cantidad > p.getStock()) {
                System.out.println("Stock insuficiente. Stock actual: " + p.getStock());
                return;
            }

            System.out.print("Canal (MOSTRADOR/ONLINE/REDES): ");
            String canal = sc.nextLine();

            double total = p.precioFinal() * cantidad;
            Venta v = new Venta(sku, clienteId, cantidad, canal, total);

            ventaRepo.guardar(v);
            productoRepo.actualizarStock(sku, p.getStock() - cantidad);

            System.out.println("Venta registrada. Total: " + total);
            buffer.agregar("Venta SKU " + sku + " x" + cantidad);
        } catch (Exception e) {
            System.out.println("Error al registrar venta: " + e.getMessage());
        }
    }

    private static void listarVentas() {
        try {
            List<Venta> lista = ventaRepo.listar();
            if (lista.isEmpty()) {
                System.out.println("No hay ventas registradas.");
            } else {
                System.out.println("ID | SKU | ClienteID | Cantidad | Canal | Total");
                for (Venta v : lista) {
                    System.out.printf("%d | %s | %d | %d | %s | %.2f%n",
                            v.getId(), v.getSku(), v.getClienteId(),
                            v.getCantidad(), v.getCanal(), v.getTotal());
                }
            }
            buffer.agregar("Listar ventas");
        } catch (Exception e) {
            System.out.println("Error al listar ventas: " + e.getMessage());
        }
    }

    private static void mostrarBajoStock() {
        try {
            List<Producto> lista = productoRepo.listar();
            System.out.println("Productos con stock bajo:");
            for (Producto p : lista) {
                if (p.stockBajo()) {
                    System.out.printf("%s | %s | stock=%d | umbral=%d%n",
                            p.getSku(), p.getNombre(), p.getStock(), p.getUmbralBajo());
                }
            }
            buffer.agregar("Mostrar bajo stock");
        } catch (Exception e) {
            System.out.println("Error al consultar bajo stock: " + e.getMessage());
        }
    }

    private static void exportarBajoStock() {
        try {
            List<Producto> lista = productoRepo.listar();
            List<String[]> filas = new ArrayList<>();
            filas.add(new String[]{"sku","nombre","linea","stock","umbral"});

            for (Producto p : lista) {
                if (p.stockBajo()) {
                    filas.add(new String[]{
                            p.getSku(),
                            p.getNombre(),
                            p.getLinea(),
                            String.valueOf(p.getStock()),
                            String.valueOf(p.getUmbralBajo())
                    });
                }
            }

            ArchivoCSV.exportar("productos_bajo_stock.csv", filas);
            System.out.println("Archivo productos_bajo_stock.csv generado.");
            buffer.agregar("Exportar bajo stock CSV");
        } catch (Exception e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }

    private static void verEventos() {
        String[] eventos = buffer.obtenerSnapshot();
        System.out.println("Últimos eventos:");
        for (String e : eventos) {
            if (e != null) {
                System.out.println("- " + e);
            }
        }
    }
    
    private static void modificarCliente() {
        try {
            System.out.print("Ingrese ID del cliente a modificar: ");
            int id = Integer.parseInt(sc.nextLine());

            List<Cliente> lista = clienteRepo.listar();
            Cliente encontrado = null;

            for (Cliente c : lista) {
                if (c.getId() == id) {
                    encontrado = c;
                    break;
                }
            }

            if (encontrado == null) {
                System.out.println("No existe un cliente con ese ID.");
                return;
            }

            System.out.println("Cliente actual:");
            System.out.println("DNI: " + encontrado.getDni());
            System.out.println("Nombre: " + encontrado.getNombre());
            System.out.println("Contacto: " + encontrado.getContacto());

            System.out.print("Nuevo DNI (ENTER para mantener): ");
            String nuevoDni = sc.nextLine();
            if (!nuevoDni.trim().isEmpty()) encontrado.setDni(nuevoDni);

            System.out.print("Nuevo nombre (ENTER para mantener): ");
            String nuevoNombre = sc.nextLine();
            if (!nuevoNombre.trim().isEmpty()) encontrado.setNombre(nuevoNombre);

            System.out.print("Nuevo contacto (ENTER para mantener): ");
            String nuevoContacto = sc.nextLine();
            if (!nuevoContacto.trim().isEmpty()) encontrado.setContacto(nuevoContacto);

            // Actualizar en BD
            clienteRepo.actualizar(encontrado);

            System.out.println("Cliente actualizado con éxito.");
            buffer.agregar("Modificación cliente ID " + id);

        } catch (Exception e) {
            System.out.println("Error al modificar cliente: " + e.getMessage());
        }
    }

}