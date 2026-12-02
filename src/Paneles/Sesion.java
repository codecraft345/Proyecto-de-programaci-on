package Paneles;

import java.util.Arrays;
import javax.swing.table.DefaultTableModel;

// Estado compartido durante la ejecución; no reemplaza una base de datos.
final class Sesion {
    static String usuario;
    static final DefaultTableModel productos = modelo("Código", "Nombre", "Tipo", "Categoría", "Proveedor", "Precio compra", "Precio venta", "Stock", "Stock mínimo", "Vence", "Marca");
    static final DefaultTableModel proveedores = modelo("Contacto", "Teléfono", "Empresa", "Email", "RNC");
    private static DefaultTableModel modelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
    }
    // Cuenta exclusivamente de demostración, hasta integrar autenticación real.
    static boolean validar(String nombre, char[] clave) {
        return "demo".equals(nombre) && Arrays.equals(clave, new char[]{'d','e','m','o','1','2','3'});
    }
    private Sesion() {}
}
