package infra;

import dominio.Venta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaRepoMySQL implements VentaRepo {

    @Override
    public void guardar(Venta v) {
        // Se asume que la tabla ventas tiene:
        // id, producto_id, cliente_id, cantidad, metodo_pago, total, canal, fecha
        String sql = "INSERT INTO ventas (producto_id, cliente_id, cantidad, metodo_pago, total, canal) " +
                     "SELECT id, ?, ?, 'Efectivo', ?, ? FROM productos WHERE sku = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, v.getClienteId());
            stmt.setInt(2, v.getCantidad());
            stmt.setDouble(3, v.getTotal());
            stmt.setString(4, v.getCanal());
            stmt.setString(5, v.getSku());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error guardando venta en la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado guardando venta", e);
        }
    }

    @Override
    public List<Venta> listar() {
        List<Venta> lista = new ArrayList<>();

        String sql = """
                SELECT v.id, p.sku, v.cliente_id, v.cantidad, v.canal, v.total
                FROM ventas v
                JOIN productos p ON v.producto_id = p.id
                ORDER BY v.id DESC
                """;

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Venta(
                        rs.getInt("id"),
                        rs.getString("sku"),
                        rs.getInt("cliente_id"),
                        rs.getInt("cantidad"),
                        rs.getString("canal"),
                        rs.getDouble("total")
                ));
            }

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error listando ventas desde la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado listando ventas", e);
        }

        return lista;
    }
}
