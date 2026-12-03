package Paneles;

import java.util.Arrays;
import javax.swing.table.DefaultTableModel;

// Estado compartido durante la ejecución; no reemplaza una base de datos.
final class Sesion {
    static String usuario;
    static final DefaultTableModel productos = modelo("Código", "Nombre", "Tipo", "Categoría", "Proveedor", "Precio compra", "Precio venta", "Stock", "Stock mínimo", "Vence", "Marca");
    static final DefaultTableModel proveedores = modelo("Contacto", "Teléfono", "Empresa", "Email", "RNC");
    static final DefaultTableModel movimientos = modelo("Fecha", "Código", "Producto", "Tipo", "Cantidad", "Motivo", "Usuario");

    // Proveedores de prueba (el documento indica 4) para que el combo "Proveedor" aparezca lleno.
    static {
        proveedores.addRow(new Object[]{"Carlos Méndez", "809-555-0101", "Lácteos del Cibao SRL", "ventas@lacteoscibao.example.com", "101234561"});
        proveedores.addRow(new Object[]{"María Peña", "829-555-0102", "Carnes y Embutidos Premium", "contacto@carnespremium.example.com", "101234572"});
        proveedores.addRow(new Object[]{"José Rodríguez", "849-555-0103", "Bebidas Nacionales SRL", "pedidos@bebidasnacionales.example.com", "101234583"});
        proveedores.addRow(new Object[]{"Ana Martínez", "809-555-0104", "Distribuidora Agrícola Dominicana", "ventas@agricoladominicana.example.com", "101234594"});
    }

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
