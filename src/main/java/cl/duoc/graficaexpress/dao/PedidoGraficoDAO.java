package cl.duoc.graficaexpress.dao;

import cl.duoc.graficaexpress.model.EstadoPedido;
import cl.duoc.graficaexpress.model.PedidoGrafico;
import java.util.List;

public interface PedidoGraficoDAO {
    List<PedidoGrafico> listarTodos() throws PersistenciaException;
    void insertar(PedidoGrafico pedido) throws PersistenciaException;
    void actualizarEstado(String codigo, EstadoPedido nuevoEstado) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
}