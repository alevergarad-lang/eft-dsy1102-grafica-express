package cl.duoc.graficaexpress.model;

public enum EstadoPedido {
    EN_DISENO("En diseño"),
    EN_IMPRESION("En impresión"),
    TERMINADO("Terminado"),
    ENTREGADO("Entregado");

    private final String etiqueta;

    EstadoPedido(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public static EstadoPedido desdeEtiqueta(String texto) {
        for (EstadoPedido estado : values()) {
            if (estado.etiqueta.equalsIgnoreCase(texto) || estado.name().equalsIgnoreCase(texto)) {
                return estado;
            }
        }
        return EN_DISENO;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}