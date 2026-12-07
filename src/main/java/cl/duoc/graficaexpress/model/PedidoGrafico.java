package cl.duoc.graficaexpress.model;

public abstract class PedidoGrafico implements Preprensa {
    protected String codigo;
    protected String descripcion;
    protected int cantidad;
    protected EstadoPedido estado;
    protected Cliente cliente;

    public PedidoGrafico() {
    }

    public PedidoGrafico(String codigo, String descripcion, int cantidad, EstadoPedido estado, Cliente cliente) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.estado = estado;
        this.cliente = cliente;
    }

    public abstract String getTipoPedido();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // Métodos auxiliares para enlazar columnas directamente en la TableView de JavaFX
    public String getNombreCliente() {
        return cliente != null ? cliente.getNombreCompleto() : "";
    }

    public String getRutCliente() {
        return cliente != null ? cliente.getRut() : "";
    }
}