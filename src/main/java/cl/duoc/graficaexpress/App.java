package cl.duoc.graficaexpress;

import cl.duoc.graficaexpress.conexion.ConexionBD;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.SQLException;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        String mensaje;
        try (Connection conn = ConexionBD.obtenerConexion()) {
            mensaje = "¡Conexión exitosa a MySQL (grafica_express)!";
        } catch (SQLException e) {
            mensaje = "Error de conexión: " + e.getMessage();
        }

        Label label = new Label(mensaje);
        Scene scene = new Scene(new StackPane(label), 450, 200);
        stage.setTitle("Gráfica Express - Prueba Inicial");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}