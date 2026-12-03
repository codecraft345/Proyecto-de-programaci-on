-- Base de datos del Sistema de Inventario para Supermercado (MySQL 8.0.16 o superior)
-- Ejecutar completo en MySQL Workbench o en el cliente de línea de comandos.
-- Usuarios de prueba: admin / admin123 (ADMINISTRADOR) y almacen / almacen123 (ALMACENISTA).

DROP DATABASE IF EXISTS supermercado;
CREATE DATABASE supermercado;
USE supermercado;

-- ------------------------------------------------------------------ TABLAS

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE proveedor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    empresa VARCHAR(100) NOT NULL,
    rnc VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE empleado (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave_hash CHAR(64) NOT NULL,
    rol ENUM('ADMINISTRADOR', 'ALMACENISTA') NOT NULL
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    categoria_id INT NOT NULL,
    proveedor_id INT NULL,
    tipo ENUM('PERECEDERO', 'NO_PERECEDERO') NOT NULL,
    precio_compra DECIMAL(10,2) NOT NULL,
    precio_venta DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    stock_minimo INT NOT NULL DEFAULT 0,
    fecha_vencimiento DATE NULL,
    marca VARCHAR(50) NULL,
    CONSTRAINT chk_stock CHECK (stock >= 0),
    CONSTRAINT chk_precios CHECK (precio_venta >= precio_compra),
    FOREIGN KEY (categoria_id) REFERENCES categoria(id),
    FOREIGN KEY (proveedor_id) REFERENCES proveedor(id) ON DELETE SET NULL
);

CREATE TABLE movimiento_inventario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    producto_id INT NOT NULL,
    empleado_id INT NOT NULL,
    tipo ENUM('ENTRADA', 'SALIDA', 'MERMA') NOT NULL,
    cantidad INT NOT NULL,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    motivo VARCHAR(200),
    CONSTRAINT chk_cantidad CHECK (cantidad > 0),
    FOREIGN KEY (producto_id) REFERENCES producto(id),
    FOREIGN KEY (empleado_id) REFERENCES empleado(id)
);

-- ------------------------------------------------------------ DATOS DE EJEMPLO

INSERT INTO categoria (nombre) VALUES
('Lácteos'), ('Carnes'), ('Frutas y vegetales'), ('Bebidas'),
('Granos'), ('Limpieza'), ('Panadería'), ('Higiene personal');

INSERT INTO proveedor (nombre, telefono, email, empresa, rnc) VALUES
('Carlos Méndez', '809-555-0101', 'cmendez@lacteosvalle.do', 'Lácteos del Valle SRL', '130-12345-1'),
('Ana Rodríguez', '809-555-0102', 'arodriguez@carnicosnorte.do', 'Cárnicos del Norte SRL', '131-23456-2'),
('Luis Peña', '829-555-0103', 'lpena@distcaribe.do', 'Distribuidora Caribe SRL', '132-34567-3'),
('María Santos', '849-555-0104', 'msantos@higienetotal.do', 'Higiene Total SRL', '133-45678-4');

INSERT INTO empleado (nombre, telefono, email, usuario, clave_hash, rol) VALUES
('Administrador General', '809-555-0201', 'admin@supermercado.do', 'admin', SHA2('admin123', 256), 'ADMINISTRADOR'),
('Almacenista Principal', '809-555-0202', 'almacen@supermercado.do', 'almacen', SHA2('almacen123', 256), 'ALMACENISTA');

INSERT INTO producto (codigo, nombre, categoria_id, proveedor_id, tipo, precio_compra, precio_venta, stock, stock_minimo, fecha_vencimiento, marca) VALUES
('P001', 'Leche entera 1L', 1, 1, 'PERECEDERO', 55.00, 70.00, 40, 10, DATE_ADD(CURDATE(), INTERVAL 20 DAY), NULL),
('P002', 'Yogurt natural 1L', 1, 1, 'PERECEDERO', 80.00, 105.00, 25, 8, DATE_ADD(CURDATE(), INTERVAL 2 DAY), NULL),
('P003', 'Queso blanco 500g', 1, 1, 'PERECEDERO', 120.00, 150.00, 15, 5, DATE_ADD(CURDATE(), INTERVAL 6 DAY), NULL),
('P004', 'Pechuga de pollo 1lb', 2, 2, 'PERECEDERO', 95.00, 125.00, 6, 10, DATE_ADD(CURDATE(), INTERVAL 5 DAY), NULL),
('P005', 'Carne molida 1lb', 2, 2, 'PERECEDERO', 110.00, 145.00, 30, 10, DATE_ADD(CURDATE(), INTERVAL 10 DAY), NULL),
('P006', 'Plátano verde', 3, NULL, 'PERECEDERO', 12.00, 18.00, 120, 30, DATE_ADD(CURDATE(), INTERVAL 8 DAY), NULL),
('P007', 'Pan de agua', 7, NULL, 'PERECEDERO', 5.00, 8.00, 80, 20, DATE_ADD(CURDATE(), INTERVAL 3 DAY), NULL),
('N001', 'Arroz selecto 5lb', 5, 3, 'NO_PERECEDERO', 150.00, 185.00, 60, 15, NULL, 'Campo Verde'),
('N002', 'Habichuelas rojas 1lb', 5, 3, 'NO_PERECEDERO', 45.00, 60.00, 4, 12, NULL, 'Don Juan'),
('N003', 'Refresco cola 2L', 4, 3, 'NO_PERECEDERO', 65.00, 85.00, 50, 12, NULL, 'Cola Max'),
('N004', 'Agua mineral 500ml', 4, 3, 'NO_PERECEDERO', 12.00, 20.00, 200, 50, NULL, 'Fuente Pura'),
('N005', 'Detergente líquido 1L', 6, 4, 'NO_PERECEDERO', 140.00, 180.00, 35, 10, NULL, 'Brillo'),
('N006', 'Jabón de baño', 8, 4, 'NO_PERECEDERO', 25.00, 40.00, 8, 15, NULL, 'Suave'),
('N007', 'Champú 400ml', 8, 4, 'NO_PERECEDERO', 165.00, 215.00, 20, 6, NULL, 'Cabello Sano'),
('N008', 'Papel higiénico 4 rollos', 6, 4, 'NO_PERECEDERO', 90.00, 120.00, 45, 12, NULL, 'Confort Plus');

INSERT INTO movimiento_inventario (producto_id, empleado_id, tipo, cantidad, motivo) VALUES
(1, 2, 'ENTRADA', 20, 'Reposición semanal'),
(8, 2, 'ENTRADA', 30, 'Compra a proveedor'),
(4, 1, 'SALIDA', 4, 'Venta del día'),
(2, 2, 'MERMA', 3, 'Producto dañado');

SHOW TABLES;
