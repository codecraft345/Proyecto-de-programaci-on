package Paneles;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/** Todas las consultas a MySQL del sistema. Cada método abre y cierra su propia conexión. */
final class Db {

    /** Elemento de un combo: guarda el id de la base y el texto que se muestra. */
    static final class Item {
        final int id;
        final String texto;
        Item(int id, String texto) { this.id = id; this.texto = texto; }
        @Override public String toString() { return texto; }
    }

    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Db() {}

    // ---------------------------------------------------------------- utilidades

    /** Traduce los errores más comunes de MySQL a mensajes para el usuario. */
    static String mensaje(SQLException e) {
        switch (e.getErrorCode()) {
            case 1062: return "Ya existe un registro con ese valor único (código de producto o RNC).";
            case 1451: return "No se puede eliminar: tiene registros relacionados (por ejemplo, movimientos de inventario).";
            case 3819: return "Un valor no cumple las reglas de la base de datos (stock, precios o cantidad).";
            case 1406: return "Un dato es demasiado largo para su campo.";
            case 0:
                return e.getSQLState() == null
                        ? e.getMessage() // mensaje propio de la aplicación
                        : "No se pudo conectar o consultar la base de datos: " + e.getMessage();
            default: return "Error de base de datos: " + e.getMessage();
        }
    }

    private static String nz(String s) { return s == null ? "" : s; }

    private static String vacioANull(String s) { return s == null || s.trim().isEmpty() ? null : s.trim(); }

    // --------------------------------------------------------------------- login

    /** Valida usuario y contraseña (hash SHA-256) contra la tabla empleado y llena la sesión. */
    static boolean login(String usuario, char[] clave) throws SQLException {
        String sql = "SELECT id, rol FROM empleado WHERE usuario = ? AND clave_hash = ?";
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, Seguridad.sha256(clave));
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false;
                Sesion.usuario = usuario;
                Sesion.empleadoId = rs.getInt("id");
                Sesion.rol = rs.getString("rol");
                return true;
            }
        }
    }

    // --------------------------------------------------------------- proveedores

    static void cargarProveedores() throws SQLException {
        DefaultTableModel m = Sesion.proveedores;
        m.setRowCount(0);
        String sql = "SELECT id, nombre, telefono, email, empresa, rnc FROM proveedor ORDER BY empresa";
        try (Connection con = Conexion.obtener(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                m.addRow(new Object[]{rs.getString("nombre"), nz(rs.getString("telefono")), rs.getString("empresa"),
                        nz(rs.getString("email")), rs.getString("rnc"), rs.getInt("id")});
            }
        }
    }

    /** Inserta (id == null) o actualiza (id != null) un proveedor. */
    static void guardarProveedor(Integer id, String contacto, String telefono, String empresa, String email, String rnc) throws SQLException {
        String sql = id == null
                ? "INSERT INTO proveedor (nombre, telefono, email, empresa, rnc) VALUES (?, ?, ?, ?, ?)"
                : "UPDATE proveedor SET nombre = ?, telefono = ?, email = ?, empresa = ?, rnc = ? WHERE id = ?";
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, contacto);
            ps.setString(2, vacioANull(telefono));
            ps.setString(3, vacioANull(email));
            ps.setString(4, empresa);
            ps.setString(5, rnc);
            if (id != null) ps.setInt(6, id);
            ps.executeUpdate();
        }
    }

    /** Los productos del proveedor quedan sin proveedor (ON DELETE SET NULL). */
    static void eliminarProveedor(int id) throws SQLException {
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement("DELETE FROM proveedor WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    static List<Item> proveedores() throws SQLException {
        return items("SELECT id, empresa FROM proveedor ORDER BY empresa");
    }

    static List<Item> categorias() throws SQLException {
        return items("SELECT id, nombre FROM categoria ORDER BY nombre");
    }

    private static List<Item> items(String sql) throws SQLException {
        List<Item> lista = new ArrayList<>();
        try (Connection con = Conexion.obtener(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(new Item(rs.getInt(1), rs.getString(2)));
        }
        return lista;
    }

    // ----------------------------------------------------------------- productos

    static void cargarProductos() throws SQLException {
        DefaultTableModel m = Sesion.productos;
        m.setRowCount(0);
        String sql = "SELECT p.id, p.codigo, p.nombre, p.tipo, c.nombre AS categoria, pr.empresa AS proveedor, p.proveedor_id, "
                + "p.precio_compra, p.precio_venta, p.stock, p.stock_minimo, p.fecha_vencimiento, p.marca "
                + "FROM producto p JOIN categoria c ON c.id = p.categoria_id "
                + "LEFT JOIN proveedor pr ON pr.id = p.proveedor_id ORDER BY p.codigo";
        try (Connection con = Conexion.obtener(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int pid = rs.getInt("proveedor_id");
                Integer proveedorId = rs.wasNull() ? null : Integer.valueOf(pid);
                java.sql.Date vence = rs.getDate("fecha_vencimiento");
                m.addRow(new Object[]{
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        "PERECEDERO".equals(rs.getString("tipo")) ? "Perecedero" : "No perecedero",
                        rs.getString("categoria"),
                        nz(rs.getString("proveedor")),
                        rs.getBigDecimal("precio_compra"),
                        rs.getBigDecimal("precio_venta"),
                        rs.getInt("stock"),
                        rs.getInt("stock_minimo"),
                        vence == null ? "" : vence.toLocalDate().toString(), // AAAA-MM-DD
                        nz(rs.getString("marca")),
                        rs.getInt("id"),
                        proveedorId});
            }
        }
    }

    /** proveedorId == 0 significa "sin proveedor". vence solo aplica a perecederos (null si no). */
    static void insertarProducto(String codigo, String nombre, int categoriaId, int proveedorId, boolean perecedero,
                                 BigDecimal compra, BigDecimal venta, int stock, int minimo, LocalDate vence, String marca) throws SQLException {
        String sql = "INSERT INTO producto (codigo, nombre, categoria_id, proveedor_id, tipo, precio_compra, precio_venta, "
                + "stock, stock_minimo, fecha_vencimiento, marca) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setInt(3, categoriaId);
            if (proveedorId == 0) ps.setNull(4, Types.INTEGER); else ps.setInt(4, proveedorId);
            ps.setString(5, perecedero ? "PERECEDERO" : "NO_PERECEDERO");
            ps.setBigDecimal(6, compra);
            ps.setBigDecimal(7, venta);
            ps.setInt(8, stock);
            ps.setInt(9, minimo);
            if (vence == null) ps.setNull(10, Types.DATE); else ps.setDate(10, java.sql.Date.valueOf(vence));
            ps.setString(11, vacioANull(marca));
            ps.executeUpdate();
        }
    }

    /** No toca el stock: el stock solo cambia mediante movimientos. */
    static void actualizarProducto(int id, String codigo, String nombre, int categoriaId, int proveedorId, boolean perecedero,
                                   BigDecimal compra, BigDecimal venta, int minimo, LocalDate vence, String marca) throws SQLException {
        String sql = "UPDATE producto SET codigo = ?, nombre = ?, categoria_id = ?, proveedor_id = ?, tipo = ?, "
                + "precio_compra = ?, precio_venta = ?, stock_minimo = ?, fecha_vencimiento = ?, marca = ? WHERE id = ?";
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setInt(3, categoriaId);
            if (proveedorId == 0) ps.setNull(4, Types.INTEGER); else ps.setInt(4, proveedorId);
            ps.setString(5, perecedero ? "PERECEDERO" : "NO_PERECEDERO");
            ps.setBigDecimal(6, compra);
            ps.setBigDecimal(7, venta);
            ps.setInt(8, minimo);
            if (vence == null) ps.setNull(9, Types.DATE); else ps.setDate(9, java.sql.Date.valueOf(vence));
            ps.setString(10, vacioANull(marca));
            ps.setInt(11, id);
            ps.executeUpdate();
        }
    }

    /** Falla (error 1451) si el producto tiene movimientos registrados. */
    static void eliminarProducto(int id) throws SQLException {
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement("DELETE FROM producto WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // --------------------------------------------------------------- movimientos

    static void cargarMovimientos() throws SQLException {
        DefaultTableModel m = Sesion.movimientos;
        m.setRowCount(0);
        String sql = "SELECT mv.fecha, p.codigo, p.nombre, mv.tipo, mv.cantidad, mv.motivo, e.usuario "
                + "FROM movimiento_inventario mv JOIN producto p ON p.id = mv.producto_id "
                + "JOIN empleado e ON e.id = mv.empleado_id ORDER BY mv.fecha DESC, mv.id DESC";
        try (Connection con = Conexion.obtener(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String tipo = rs.getString("tipo");
                m.addRow(new Object[]{
                        rs.getTimestamp("fecha").toLocalDateTime().format(FECHA_HORA),
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        tipo.charAt(0) + tipo.substring(1).toLowerCase(), // ENTRADA -> Entrada
                        rs.getInt("cantidad"),
                        nz(rs.getString("motivo")),
                        rs.getString("usuario")});
            }
        }
    }

    /**
     * Registra una entrada, salida o merma y actualiza el stock en UNA sola transacción.
     * Devuelve el nuevo stock. Si algo falla, no se guarda ni el movimiento ni el cambio de stock.
     */
    static int registrarMovimiento(int productoId, int empleadoId, String tipo, int cantidad, String motivo) throws SQLException {
        String tipoDb = tipo.toUpperCase();
        try (Connection con = Conexion.obtener()) {
            con.setAutoCommit(false);
            try {
                int stock;
                try (PreparedStatement ps = con.prepareStatement("SELECT stock FROM producto WHERE id = ? FOR UPDATE")) {
                    ps.setInt(1, productoId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("El producto ya no existe.");
                        stock = rs.getInt(1);
                    }
                }
                int nuevo = tipoDb.equals("ENTRADA") ? stock + cantidad : stock - cantidad;
                if (nuevo < 0) throw new SQLException("No hay existencias suficientes. Stock actual: " + stock);
                try (PreparedStatement ps = con.prepareStatement("UPDATE producto SET stock = ? WHERE id = ?")) {
                    ps.setInt(1, nuevo);
                    ps.setInt(2, productoId);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO movimiento_inventario (producto_id, empleado_id, tipo, cantidad, motivo) VALUES (?, ?, ?, ?, ?)")) {
                    ps.setInt(1, productoId);
                    ps.setInt(2, empleadoId);
                    ps.setString(3, tipoDb);
                    ps.setInt(4, cantidad);
                    ps.setString(5, vacioANull(motivo));
                    ps.executeUpdate();
                }
                con.commit();
                return nuevo;
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }
}
