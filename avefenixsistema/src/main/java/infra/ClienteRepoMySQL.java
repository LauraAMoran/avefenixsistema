package infra;

import dominio.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepoMySQL implements ClienteRepo {

    @Override
    public void guardar(Cliente c) {
        String sql = "INSERT INTO clientes (dni_cuit, nombre, contacto) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, c.getDni());
            stmt.setString(2, c.getNombre());
            stmt.setString(3, c.getContacto());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    c.setId(rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error guardando cliente en la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado guardando cliente", e);
        }
    }

    @Override
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id, dni_cuit, nombre, contacto FROM clientes";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("dni_cuit"),
                        rs.getString("nombre"),
                        rs.getString("contacto")
                ));
            }

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error listando clientes desde la BD", e);
        } catch (Exception e) {
            throw new ExcepcionPersistencia("Error inesperado listando clientes", e);
        }

        return lista;
    }
    
    @Override
    public void actualizar(Cliente c) {
        String sql = "UPDATE clientes SET dni_cuit=?, nombre=?, contacto=? WHERE id=?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getDni());
            stmt.setString(2, c.getNombre());
            stmt.setString(3, c.getContacto());
            stmt.setInt(4, c.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new ExcepcionPersistencia("Error actualizando cliente", e);
        }
    }

}