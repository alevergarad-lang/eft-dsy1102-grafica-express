package cl.duoc.graficaexpress.model;

public class TarjetaPresentacion extends PedidoGrafico {
    private String tipoPapel;
    private String laminado;

    public TarjetaPresentacion() {
    }

    public TarjetaPresentacion(String codigo, String descripcion, int cantidad, EstadoPedido estado,
                               Cliente cliente, String tipoPapel, String laminado) {
        super(codigo, descripcion, cantidad, estado, cliente);
        this.tipoPapel = tipoPapel;
        this.laminado = laminado;
    }

    @Override
    public String getTipoPedido() {
        return "TARJETA";
    }

    @Override
    public double calcularCostoTotal() {
        double costoUnitario = "Sin laminado".equalsIgnoreCase(laminado) ? 90 : 130;
        return costoUnitario * cantidad;
    }

    @Override
    public String obtenerDetalleTecnico() {
        return "Tarjetas " + tipoPapel + " - Laminado: " + laminado;
    }

    public String getTipoPapel() {
        return tipoPapel;
    }

    public void setTipoPapel(String tipoPapel) {
        this.tipoPapel = tipoPapel;
    }

    public String getLaminado() {
        return laminado;
    }

    public void setLaminado(String laminado) {
        this.laminado = laminado;
    }
}