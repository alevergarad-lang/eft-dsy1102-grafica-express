module cl.duoc.graficaexpress {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.graficaexpress to javafx.fxml;
    // opens cl.duoc.graficaexpress.controller to javafx.fxml;
    opens cl.duoc.graficaexpress.model to javafx.base;

    exports cl.duoc.graficaexpress;
}