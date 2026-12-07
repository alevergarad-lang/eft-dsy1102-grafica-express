-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 07-12-2026 a las 19:32:54
-- Versión del servidor: 10.11.16-MariaDB
-- Versión de PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `grafica_express`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `rut` varchar(12) NOT NULL,
  `nombre_completo` varchar(100) NOT NULL,
  `telefono` varchar(9) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`rut`, `nombre_completo`, `telefono`) VALUES
('15987654-2', 'Rodrigo Muñoz Pérez', '912345678'),
('18456123-9', 'Camila Soto Rojas', '987654321');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedido_grafico`
--

CREATE TABLE `pedido_grafico` (
  `codigo` varchar(8) NOT NULL,
  `descripcion` varchar(150) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `estado` varchar(25) NOT NULL,
  `tipo_pedido` varchar(20) NOT NULL,
  `material_pendon` varchar(20) DEFAULT NULL,
  `alto_cm` int(11) DEFAULT NULL,
  `tipo_papel` varchar(25) DEFAULT NULL,
  `laminado` varchar(20) DEFAULT NULL,
  `forma_corte` varchar(20) DEFAULT NULL,
  `resistente_agua` tinyint(1) DEFAULT NULL,
  `rut_cliente` varchar(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `pedido_grafico`
--

INSERT INTO `pedido_grafico` (`codigo`, `descripcion`, `cantidad`, `estado`, `tipo_pedido`, `material_pendon`, `alto_cm`, `tipo_papel`, `laminado`, `forma_corte`, `resistente_agua`, `rut_cliente`) VALUES
('PED-1001', 'Pendón fachada tienda principal', 2, 'En diseño', 'PENDON', 'Lona PVC', 200, NULL, NULL, NULL, NULL, '18456123-9');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `pedido_grafico`
--
ALTER TABLE `pedido_grafico`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `fk_pedido_cliente` (`rut_cliente`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `pedido_grafico`
--
ALTER TABLE `pedido_grafico`
  ADD CONSTRAINT `fk_pedido_cliente` FOREIGN KEY (`rut_cliente`) REFERENCES `cliente` (`rut`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
