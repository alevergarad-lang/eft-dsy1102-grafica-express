package cl.duoc.graficaexpress.model;

public class AdhesivoTroquelado extends PedidoGrafico {
    private String formaCorte;
    private boolean resistenteAgua;

    public AdhesivoTroquelado() {
    }

    public AdhesivoTroquelado(String codigo, String descripcion, int cantidad, EstadoPedido estado,
                              Cliente cliente, String formaCorte, boolean resistenteAgua) {
        super(codigo, descripcion, cantidad, estado, cliente);
        this.formaCorte = formaCorte;
        this.resistenteAgua = resistenteAgua;
    }

    @Override
    public String getTipoPedido() {
        return "ADHESIVO";
    }

    @Override
    public double calcularCostoTotal() {
        double costoUnitario = resistenteAgua ? 450 : 280;
        return costoUnitario * cantidad;
    }

    @Override
    public String obtenerDetalleTecnico() {
        return "Adhesivo corte " + formaCorte + (resistenteAgua ? " (Impermeable)" : " (Estándar)");
    }

    public String getFormaCorte() {
        return formaCorte;
    }

    public void setFormaCorte(String formaCorte) {
        this.formaCorte = formaCorte;
    }

    public boolean isResistenteAgua() {
        return resistenteAgua;
    }

    public void setResistenteAgua(boolean resistenteAgua) {
        this.resistenteAgua = resistenteAgua;
    }
}