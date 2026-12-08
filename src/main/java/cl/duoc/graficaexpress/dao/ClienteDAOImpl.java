package cl.duoc.graficaexpress.dao;

import cl.duoc.graficaexpress.conexion.ConexionBD;
import cl.duoc.graficaexpress.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public List<Cliente> listarTodos() throws PersistenciaException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono FROM cliente ORDER BY nombre_completo";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                clientes.add(c);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los clientes desde la base de datos.", e);
        }
        return clientes;
    }

    @Override
    public Cliente buscarPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT rut, nombre_completo, telefono FROM cliente WHERE rut = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rut);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombre_completo"),
                            rs.getString("telefono")
                    );
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar el cliente con RUT: " + rut, e);
        }
        return null;
    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO cliente (rut, nombre_completo, telefono) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getRut());
            stmt.setString(2, cliente.getNombreCompleto());
            stmt.setString(3, cliente.getTelefono());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar el cliente: " + e.getMessage(), e);
        }
    }
}
