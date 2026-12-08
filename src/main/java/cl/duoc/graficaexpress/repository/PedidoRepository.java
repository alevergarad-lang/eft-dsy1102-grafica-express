package cl.duoc.graficaexpress.repository;

import cl.duoc.graficaexpress.dao.ClienteDAO;
import cl.duoc.graficaexpress.dao.ClienteDAOImpl;
import cl.duoc.graficaexpress.dao.PedidoGraficoDAO;
import cl.duoc.graficaexpress.dao.PedidoGraficoDAOImpl;
import cl.duoc.graficaexpress.dao.PersistenciaException;
import cl.duoc.graficaexpress.model.Cliente;
import cl.duoc.graficaexpress.model.EstadoPedido;
import cl.duoc.graficaexpress.model.PedidoGrafico;

import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {

    private final PedidoGraficoDAO pedidoDAO;
    private final ClienteDAO clienteDAO;
    private final List<PedidoGrafico> pedidosEnMemoria;

    public PedidoRepository() {
        this.pedidoDAO = new PedidoGraficoDAOImpl();
        this.clienteDAO = new ClienteDAOImpl();
        this.pedidosEnMemoria = new ArrayList<>();
    }

    public List<PedidoGrafico> obtenerTodosLosPedidos() throws PersistenciaException {
        pedidosEnMemoria.clear();
        pedidosEnMemoria.addAll(pedidoDAO.listarTodos());
        return new ArrayList<>(pedidosEnMemoria);
    }

    public List<Cliente> obtenerTodosLosClientes() throws PersistenciaException {
        return clienteDAO.listarTodos();
    }

    public void registrarCliente(Cliente cliente) throws PersistenciaException {
        if (cliente.getRut() == null || cliente.getRut().isBlank()) {
            throw new PersistenciaException("El RUT del cliente es obligatorio.");
        }
        if (cliente.getNombreCompleto() == null || cliente.getNombreCompleto().isBlank()) {
            throw new PersistenciaException("El nombre del cliente es obligatorio.");
        }
        if (clienteDAO.buscarPorRut(cliente.getRut().trim()) != null) {
            throw new PersistenciaException("Ya existe un cliente registrado con el RUT " + cliente.getRut());
        }
        clienteDAO.insertar(cliente);
    }

    public void registrarPedido(PedidoGrafico nuevoPedido) throws PersistenciaException {
        if (nuevoPedido.getCodigo() == null || nuevoPedido.getCodigo().isBlank()) {
            throw new PersistenciaException("El código del pedido es obligatorio.");
        }
        if (nuevoPedido.getCantidad() <= 0) {
            throw new PersistenciaException("La cantidad debe ser mayor a cero.");
        }
        if (nuevoPedido.getCliente() == null) {
            throw new PersistenciaException("Debe seleccionar un cliente válido para el pedido.");
        }

        for (PedidoGrafico p : pedidosEnMemoria) {
            if (p.getCodigo().equalsIgnoreCase(nuevoPedido.getCodigo().trim())) {
                throw new PersistenciaException("Ya existe un pedido con el código " + nuevoPedido.getCodigo());
            }
        }

        pedidoDAO.insertar(nuevoPedido);
        pedidosEnMemoria.add(nuevoPedido);
    }

    public void cambiarEstadoPedido(String codigo, EstadoPedido nuevoEstado) throws PersistenciaException {
        pedidoDAO.actualizarEstado(codigo, nuevoEstado);
        for (PedidoGrafico p : pedidosEnMemoria) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                p.setEstado(nuevoEstado);
                break;
            }
        }
    }

    public void eliminarPedido(String codigo) throws PersistenciaException {
        pedidoDAO.eliminar(codigo);
        pedidosEnMemoria.removeIf(p -> p.getCodigo().equalsIgnoreCase(codigo));
    }

    public List<PedidoGrafico> filtrarPorEstado(EstadoPedido estado) {
        if (estado == null) {
            return new ArrayList<>(pedidosEnMemoria);
        }
        List<PedidoGrafico> filtrados = new ArrayList<>();
        for (PedidoGrafico p : pedidosEnMemoria) {
            if (p.getEstado() == estado) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    public double calcularIngresosTotales() {
        double total = 0;
        for (PedidoGrafico p : pedidosEnMemoria) {
            total += p.calcularCostoTotal();
        }
        return total;
    }
}