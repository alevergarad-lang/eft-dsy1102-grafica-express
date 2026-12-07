package cl.duoc.graficaexpress.model;

public class PendonPublicitario extends PedidoGrafico {
    private String materialPendon;
    private int altoCm;

    public PendonPublicitario() {
    }

    public PendonPublicitario(String codigo, String descripcion, int cantidad, EstadoPedido estado,
                              Cliente cliente, String materialPendon, int altoCm) {
        super(codigo, descripcion, cantidad, estado, cliente);
        this.materialPendon = materialPendon;
        this.altoCm = altoCm;
    }

    @Override
    public String getTipoPedido() {
        return "PENDON";
    }

    @Override
    public double calcularCostoTotal() {
        double tarifaBase = "Lona PVC".equalsIgnoreCase(materialPendon) ? 8500 : 10500;
        return tarifaBase * (altoCm / 100.0) * cantidad;
    }

    @Override
    public String obtenerDetalleTecnico() {
        return "Pendón " + materialPendon + " (" + altoCm + " cm alto)";
    }

    public String getMaterialPendon() {
        return materialPendon;
    }

    public void setMaterialPendon(String materialPendon) {
        this.materialPendon = materialPendon;
    }

    public int getAltoCm() {
        return altoCm;
    }

    public void setAltoCm(int altoCm) {
        this.altoCm = altoCm;
    }
}