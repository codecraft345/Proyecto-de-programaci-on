package Paneles;

import javax.swing.table.DefaultTableModel;

// Estado compartido durante la ejecución. Los datos viven en MySQL; estos modelos solo
// son una copia para mostrar en las tablas y se recargan desde la base (ver Db).
// Las columnas "id" y "proveedor_id" van al final y las pantallas las ocultan.
final class Sesion {
    static String usuario;
    static int empleadoId;
    static String rol;

    static final DefaultTableModel productos = modelo("Código", "Nombre", "Tipo", "Categoría", "Proveedor", "Precio compra", "Precio venta", "Stock", "Stock mínimo", "Vence", "Marca", "id", "proveedor_id");
    static final DefaultTableModel proveedores = modelo("Contacto", "Teléfono", "Empresa", "Email", "RNC", "id");
    static final DefaultTableModel movimientos = modelo("Fecha", "Código", "Producto", "Tipo", "Cantidad", "Motivo", "Usuario");

    static boolean esAdmin() {
        return usuario != null && "ADMINISTRADOR".equals(rol);
    }

    private static DefaultTableModel modelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
    }

    private Sesion() {}
}
