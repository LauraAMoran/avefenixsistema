package infra;

import dominio.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductoRepoMySQL implements ProductoRepo {

    @Override
    public void guardar(Producto p) {
        String sql = "INSERT INTO productos (sku, nombre, categoria, marca, precio_base, stock_actual, umbral_bajo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getSku());
            stmt.setString(2, p.getNombre());
            stmt.setString(3, p.getCategoria());
            stmt.setString(4, p.getLinea());
            stmt.setDouble(5, p.getPrecioBase());
            stmt.setInt(6, p.getStock());
            stmt.setInt(7, p.getUmbralBajo());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error guardando producto en la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado guardando producto", e);
        }
    }

    @Override
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT sku, nombre, categoria, marca, precio_base, stock_actual, umbral_bajo FROM productos";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Producto(
                        rs.getString("sku"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getString("marca"),
                        rs.getDouble("precio_base"),
                        rs.getInt("stock_actual"),
                        rs.getInt("umbral_bajo")
                ));
            }

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error listando productos desde la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado listando productos", e);
        }

        return lista;
    }

    @Override
    public Optional<Producto> buscarPorSku(String sku) {
        String sql = "SELECT sku, nombre, categoria, marca, precio_base, stock_actual, umbral_bajo FROM productos WHERE sku = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sku);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                Producto p = new Producto(
                        rs.getString("sku"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getString("marca"),
                        rs.getDouble("precio_base"),
                        rs.getInt("stock_actual"),
                        rs.getInt("umbral_bajo")
                );
                return Optional.of(p);
            }

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error buscando producto por SKU en la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado buscando producto", e);
        }
    }

    @Override
    public void actualizarStock(String sku, int nuevoStock) {
        String sql = "UPDATE productos SET stock_actual = ? WHERE sku = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, nuevoStock);
            stmt.setString(2, sku);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error actualizando stock en la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado actualizando stock", e);
        }
    }
}