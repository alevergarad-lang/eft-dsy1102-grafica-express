package cl.duoc.graficaexpress.dao;

import cl.duoc.graficaexpress.conexion.ConexionBD;
import cl.duoc.graficaexpress.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoGraficoDAOImpl implements PedidoGraficoDAO {

    @Override
    public List<PedidoGrafico> listarTodos() throws PersistenciaException {
        List<PedidoGrafico> pedidos = new ArrayList<>();
        String sql = """
                SELECT p.codigo, p.descripcion, p.cantidad, p.estado, p.tipo_pedido,
                       p.material_pendon, p.alto_cm, p.tipo_papel, p.laminado,
                       p.forma_corte, p.resistente_agua,
                       c.rut, c.nombre_completo, c.telefono
                FROM pedido_grafico p
                INNER JOIN cliente c ON p.rut_cliente = c.rut
                ORDER BY p.codigo
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pedidos.add(mapearPedido(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar los pedidos desde MySQL.", e);
        }
        return pedidos;
    }

    @Override
    public void insertar(PedidoGrafico pedido) throws PersistenciaException {
        String sql = """
                INSERT INTO pedido_grafico
                (codigo, descripcion, cantidad, estado, tipo_pedido,
                 material_pendon, alto_cm, tipo_papel, laminado, forma_corte, resistente_agua, rut_cliente)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pedido.getCodigo());
            stmt.setString(2, pedido.getDescripcion());
            stmt.setInt(3, pedido.getCantidad());
            stmt.setString(4, pedido.getEstado().getEtiqueta());
            stmt.setString(5, pedido.getTipoPedido());

            if (pedido instanceof PendonPublicitario pendon) {
                stmt.setString(6, pendon.getMaterialPendon());
                stmt.setInt(7, pendon.getAltoCm());
                stmt.setNull(8, Types.VARCHAR);
                stmt.setNull(9, Types.VARCHAR);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.BOOLEAN);
            } else if (pedido instanceof TarjetaPresentacion tarjeta) {
                stmt.setNull(6, Types.VARCHAR);
                stmt.setNull(7, Types.INTEGER);
                stmt.setString(8, tarjeta.getTipoPapel());
                stmt.setString(9, tarjeta.getLaminado());
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.BOOLEAN);
            } else if (pedido instanceof AdhesivoTroquelado adhesivo) {
                stmt.setNull(6, Types.VARCHAR);
                stmt.setNull(7, Types.INTEGER);
                stmt.setNull(8, Types.VARCHAR);
                stmt.setNull(9, Types.VARCHAR);
                stmt.setString(10, adhesivo.getFormaCorte());
                stmt.setBoolean(11, adhesivo.isResistenteAgua());
            }

            stmt.setString(12, pedido.getCliente().getRut());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo guardar el pedido en la base de datos: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizarEstado(String codigo, EstadoPedido nuevoEstado) throws PersistenciaException {
        String sql = "UPDATE pedido_grafico SET estado = ? WHERE codigo = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoEstado.getEtiqueta());
            stmt.setString(2, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el estado del pedido " + codigo, e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM pedido_grafico WHERE codigo = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el pedido " + codigo, e);
        }
    }

    private PedidoGrafico mapearPedido(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
                rs.getString("rut"),
                rs.getString("nombre_completo"),
                rs.getString("telefono")
        );

        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int cantidad = rs.getInt("cantidad");
        EstadoPedido estado = EstadoPedido.desdeEtiqueta(rs.getString("estado"));
        String tipo = rs.getString("tipo_pedido");

        return switch (tipo.toUpperCase()) {
            case "PENDON" -> new PendonPublicitario(
                    codigo, descripcion, cantidad, estado, cliente,
                    rs.getString("material_pendon"),
                    rs.getInt("alto_cm")
            );
            case "TARJETA" -> new TarjetaPresentacion(
                    codigo, descripcion, cantidad, estado, cliente,
                    rs.getString("tipo_papel"),
                    rs.getString("laminado")
            );
            case "ADHESIVO" -> new AdhesivoTroquelado(
                    codigo, descripcion, cantidad, estado, cliente,
                    rs.getString("forma_corte"),
                    rs.getBoolean("resistente_agua")
            );
            default -> throw new SQLException("Tipo de pedido desconocido en BD: " + tipo);
        };
    }
}