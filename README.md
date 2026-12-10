# Gráfica Express — Sistema de Gestión de Pedidos (DSY1102)

Aplicación de escritorio desarrollada en **Java 21 + JavaFX** bajo arquitectura **MVC + DAO + Repository**, conectada a una base de datos relacional **MySQL** para administrar clientes, producción gráfica, especificaciones de preprensa y estados de entrega.

## Arquitectura del Proyecto
* `model`: Jerarquía orientada a objetos (`PedidoGrafico`, `PendonPublicitario`, `TarjetaPresentacion`, `AdhesivoTroquelado`), interfaz `Preprensa`, enumeración `EstadoPedido` y entidad `Cliente`.
* `conexion`: Gestión centralizada de conexión JDBC (`ConexionBD`).
* `dao`: Persistencia con consultas parametrizadas (`PreparedStatement`) y manejo de excepciones (`ClienteDAO`, `PedidoGraficoDAO`, `PersistenciaException`).
* `repository`: Sincronización entre colecciones en memoria (`ArrayList`) y la base de datos (`PedidoRepository`).
* `controller` & `resources`: Interfaz gráfica JavaFX (`main-view.fxml` y `MainController`).
* `scripts`: Respaldo de estructura y datos iniciales (`grafica_express.sql`).

## Requisitos y Ejecución
1. Iniciar **MySQL** (XAMPP o servidor local) en el puerto `3306`.
2. Importar el archivo `scripts/grafica_express.sql` en phpMyAdmin o MySQL Workbench.
3. Ejecutar la clase principal `cl.duoc.graficaexpress.App` desde IntelliJ IDEA o mediante Maven (`mvn javafx:run`).

Modelo Entidad-Relación (MER)
El diagrama normalizado (3FN) de la base de datos grafica_express se encuentra respaldado en scripts/MER_GraficaExpress.png.

Equipo de Desarrollo (DSY1102)
Integrante 1: Alejandro Vergara (@alevergarad-lang)
Integrante 2: Vicente Vargas (@vicentvargasc)