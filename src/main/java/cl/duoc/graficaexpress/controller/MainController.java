package cl.duoc.graficaexpress.controller;

import cl.duoc.graficaexpress.dao.PersistenciaException;
import cl.duoc.graficaexpress.model.*;
import cl.duoc.graficaexpress.repository.PedidoRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.List;

public class MainController {

    // Registro de cliente
    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;

    // Registro de pedido
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Cliente> cmbCliente;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtCantidad;
    @FXML private ComboBox<String> cmbTipoPedido;

    // Paneles dinámicos por subclase
    @FXML private VBox boxPendon;
    @FXML private TextField txtMaterialPendon;
    @FXML private TextField txtAltoCm;

    @FXML private VBox boxTarjeta;
    @FXML private TextField txtTipoPapel;
    @FXML private TextField txtLaminado;

    @FXML private VBox boxAdhesivo;
    @FXML private TextField txtFormaCorte;
    @FXML private CheckBox chkResistenteAgua;

    // Tabla y filtros
    @FXML private TableView<PedidoGrafico> tblPedidos;
    @FXML private TableColumn<PedidoGrafico, String> colCodigo;
    @FXML private TableColumn<PedidoGrafico, String> colTipo;
    @FXML private TableColumn<PedidoGrafico, String> colCliente;
    @FXML private TableColumn<PedidoGrafico, String> colDescripcion;
    @FXML private TableColumn<PedidoGrafico, Integer> colCantidad;
    @FXML private TableColumn<PedidoGrafico, Double> colCosto;
    @FXML private TableColumn<PedidoGrafico, String> colEstado;

    @FXML private ComboBox<EstadoPedido> cmbFiltroEstado;
    @FXML private ComboBox<EstadoPedido> cmbNuevoEstado;
    @FXML private Label lblTotalIngresos;

    private final PedidoRepository repository = new PedidoRepository();
    private final ObservableList<PedidoGrafico> listaObservablePedidos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configurarColumnasTabla();
        cmbTipoPedido.setItems(FXCollections.observableArrayList("PENDON", "TARJETA", "ADHESIVO"));
        cmbFiltroEstado.setItems(FXCollections.observableArrayList(EstadoPedido.values()));
        cmbNuevoEstado.setItems(FXCollections.observableArrayList(EstadoPedido.values()));
        tblPedidos.setItems(listaObservablePedidos);

        cargarDatosIniciales();
    }

    private void configurarColumnasTabla() {
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipoPedido()));
        colCliente.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCliente().getNombreCompleto()));
        colDescripcion.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescripcion()));
        colCantidad.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getCantidad()).asObject());
        colCosto.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularCostoTotal()).asObject());
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado().getEtiqueta()));
    }

    private void cargarDatosIniciales() {
        try {
            cmbCliente.setItems(FXCollections.observableArrayList(repository.obtenerTodosLosClientes()));
            refrescarTabla(repository.obtenerTodosLosPedidos());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Conexión", e.getMessage());
        }
    }

    private void refrescarTabla(List<PedidoGrafico> pedidos) {
        listaObservablePedidos.setAll(pedidos);
        lblTotalIngresos.setText(String.format("Total estimado: $%,.0f", repository.calcularIngresosTotales()));
    }

    @FXML
    private void onCambiarTipoPedido() {
        String tipo = cmbTipoPedido.getValue();
        mostrarPanel(boxPendon, "PENDON".equals(tipo));
        mostrarPanel(boxTarjeta, "TARJETA".equals(tipo));
        mostrarPanel(boxAdhesivo, "ADHESIVO".equals(tipo));
    }

    private void mostrarPanel(VBox panel, boolean visible) {
        panel.setVisible(visible);
        panel.setManaged(visible);
    }

    @FXML
    private void onRegistrarCliente() {
        try {
            Cliente nuevo = new Cliente(
                    txtRutCliente.getText().trim(),
                    txtNombreCliente.getText().trim(),
                    txtTelefonoCliente.getText().trim()
            );
            repository.registrarCliente(nuevo);
            cmbCliente.setItems(FXCollections.observableArrayList(repository.obtenerTodosLosClientes()));
            txtRutCliente.clear();
            txtNombreCliente.clear();
            txtTelefonoCliente.clear();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente Registrado", "El cliente se guardó correctamente.");
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación de Cliente", e.getMessage());
        }
    }

    @FXML
    private void onRegistrarPedido() {
        try {
            String codigo = txtCodigo.getText().trim();
            Cliente cliente = cmbCliente.getValue();
            String descripcion = txtDescripcion.getText().trim();
            String tipo = cmbTipoPedido.getValue();

            if (tipo == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Datos incompletos", "Selecciona un tipo de producto.");
                return;
            }

            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            EstadoPedido estadoInicial = EstadoPedido.EN_DISENO;

            PedidoGrafico pedido = switch (tipo) {
                case "PENDON" -> new PendonPublicitario(
                        codigo, descripcion, cantidad, estadoInicial, cliente,
                        txtMaterialPendon.getText().trim(),
                        Integer.parseInt(txtAltoCm.getText().trim())
                );
                case "TARJETA" -> new TarjetaPresentacion(
                        codigo, descripcion, cantidad, estadoInicial, cliente,
                        txtTipoPapel.getText().trim(),
                        txtLaminado.getText().trim()
                );
                case "ADHESIVO" -> new AdhesivoTroquelado(
                        codigo, descripcion, cantidad, estadoInicial, cliente,
                        txtFormaCorte.getText().trim(),
                        chkResistenteAgua.isSelected()
                );
                default -> throw new IllegalArgumentException("Tipo no soportado");
            };

            repository.registrarPedido(pedido);
            refrescarTabla(repository.obtenerTodosLosPedidos());
            limpiarFormularioPedido();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Pedido Registrado", "Pedido guardado en MySQL exitosamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Formato inválido", "Cantidad y Alto (cm) deben ser números enteros.");
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar pedido", e.getMessage());
        }
    }

    @FXML
    private void onActualizarEstado() {
        PedidoGrafico seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        EstadoPedido nuevoEstado = cmbNuevoEstado.getValue();

        if (seleccionado == null || nuevoEstado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un pedido de la tabla y el nuevo estado.");
            return;
        }

        try {
            repository.cambiarEstadoPedido(seleccionado.getCodigo(), nuevoEstado);
            refrescarTabla(repository.obtenerTodosLosPedidos());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al actualizar", e.getMessage());
        }
    }

    @FXML
    private void onVerPreprensa() {
        PedidoGrafico seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un pedido para revisar su preprensa.");
            return;
        }
        mostrarAlerta(Alert.AlertType.INFORMATION, "Especificación de Preprensa", seleccionado.obtenerDetalleTecnico());
    }

    @FXML
    private void onEliminarPedido() {
        PedidoGrafico seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un pedido para eliminar.");
            return;
        }

        try {
            repository.eliminarPedido(seleccionado.getCodigo());
            refrescarTabla(repository.obtenerTodosLosPedidos());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
        }
    }

    @FXML
    private void onFiltrarEstado() {
        EstadoPedido filtro = cmbFiltroEstado.getValue();
        listaObservablePedidos.setAll(repository.filtrarPorEstado(filtro));
    }

    @FXML
    private void onLimpiarFiltro() {
        cmbFiltroEstado.setValue(null);
        listaObservablePedidos.setAll(repository.filtrarPorEstado(null));
    }

    private void limpiarFormularioPedido() {
        txtCodigo.clear();
        txtDescripcion.clear();
        txtCantidad.clear();
        txtMaterialPendon.clear();
        txtAltoCm.clear();
        txtTipoPapel.clear();
        txtLaminado.clear();
        txtFormaCorte.clear();
        chkResistenteAgua.setSelected(false);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}