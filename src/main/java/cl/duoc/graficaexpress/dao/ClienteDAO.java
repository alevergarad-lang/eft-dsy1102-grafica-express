package cl.duoc.graficaexpress.dao;

import cl.duoc.graficaexpress.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> listarTodos() throws PersistenciaException;
    Cliente buscarPorRut(String rut) throws PersistenciaException;
    void insertar(Cliente cliente) throws PersistenciaException;
}