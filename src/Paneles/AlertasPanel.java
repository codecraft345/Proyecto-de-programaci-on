package Paneles;

import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Consulta alertas generadas a partir de las existencias y fechas de vencimiento. */
public class AlertasPanel {
    private JFrame frame;
    private DefaultTableModel modelo;
    private JTable tabla;

    public AlertasPanel() { initialize(); }

    public void mostrar() {
        if (Sesion.usuario == null) { frame.dispose(); new LoginPanel().mostrar(); return; }
        cargarAlertas(); frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame("Inventario Supermercado - Alertas y Reportes");
        frame.setBounds(100, 100, 1141, 661); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        JPanel encabezado = new JPanel(null); encabezado.setBackground(new Color(255, 128, 128)); encabezado.setBounds(0, 0, 1125, 53); frame.getContentPane().add(encabezado);
        JLabel titulo = new JLabel("Inventario Supermercado - Alertas y Reportes"); titulo.setFont(new Font("Yu Gothic", Font.BOLD, 23)); titulo.setBounds(30, 9, 650, 38); encabezado.add(titulo);
        JLabel usuario = new JLabel(Sesion.usuario == null ? "Sin sesión" : Sesion.usuario); usuario.setBounds(871, 21, 105, 14); encabezado.add(usuario);
        JButton cerrar = new JButton("Cerrar sesión"); cerrar.setBounds(986, 13, 129, 31); encabezado.add(cerrar);
        cerrar.addActionListener(e -> { Sesion.usuario = null; new LoginPanel().mostrar(); frame.dispose(); });

        JMenuBar barra = new JMenuBar(); barra.setBounds(0, 53, 1125, 26); frame.getContentPane().add(barra);
        JMenu paginas = new JMenu("Páginas"); barra.add(paginas);
        JMenuItem productos = new JMenuItem("Productos"); paginas.add(productos); productos.addActionListener(e -> { new ProductosPanel().mostrar(); frame.dispose(); });
        JMenuItem proveedores = new JMenuItem("Proveedores"); paginas.add(proveedores); proveedores.addActionListener(e -> { new ProveedoresPanel().mostrar(); frame.dispose(); });
        JMenuItem movimientos = new JMenuItem("Movimientos"); paginas.add(movimientos); movimientos.addActionListener(e -> { new MovimientosPanel().mostrar(); frame.dispose(); });

        JLabel resumen = new JLabel("Revisión automática de existencias y vencimientos"); resumen.setFont(new Font("Tahoma", Font.BOLD, 17)); resumen.setBounds(20, 100, 600, 28); frame.getContentPane().add(resumen);
        JButton actualizar = new JButton("Actualizar alertas"); actualizar.setBounds(950, 100, 155, 30); frame.getContentPane().add(actualizar);
        modelo = new DefaultTableModel(new Object[]{"Código", "Producto", "Stock actual", "Stock mínimo", "Vencimiento", "Alerta", "Detalle"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tabla = new JTable(modelo); tabla.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(tabla); scroll.setBounds(10, 145, 1105, 464); frame.getContentPane().add(scroll);
        actualizar.addActionListener(e -> cargarAlertas());
    }

    private void cargarAlertas() {
        modelo.setRowCount(0);
        try { Db.cargarProductos(); }
        catch (java.sql.SQLException ex) { JOptionPane.showMessageDialog(frame, Db.mensaje(ex)); }
        LocalDate hoy = LocalDate.now();
        for (int i = 0; i < Sesion.productos.getRowCount(); i++) {
            String codigo = valor(i, 0), nombre = valor(i, 1), vence = valor(i, 9);
            int stock = entero(i, 7), minimo = entero(i, 8);
            boolean agregada = false;
            if (stock == 0) { agregar(i, "Agotado", "El producto no tiene existencias."); agregada = true; }
            else if (stock <= minimo) { agregar(i, "Stock bajo", "Quedan " + stock + " unidades; mínimo configurado: " + minimo + "."); agregada = true; }
            if (!vence.isBlank()) {
                try {
                    LocalDate fecha;
                    try { fecha = LocalDate.parse(vence, DateTimeFormatter.ofPattern("d/M/yyyy")); }
                    catch (Exception formato) { fecha = LocalDate.parse(vence); }
                    long dias = ChronoUnit.DAYS.between(hoy, fecha);
                    if (dias < 0) agregar(i, "Vencido", "Venció hace " + Math.abs(dias) + " día(s).");
                    else if (dias <= 30) agregar(i, "Próximo a vencer", "Vence en " + dias + " día(s).");
                } catch (Exception ex) {
                    // Se omiten fechas que no estén en formato día/mes/año.
                }
            }
        }
        if (modelo.getRowCount() == 0) modelo.addRow(new Object[]{"-", "Sin alertas", "-", "-", "-", "Correcto", "No hay productos que requieran atención."});
    }

    private void agregar(int fila, String alerta, String detalle) {
        modelo.addRow(new Object[]{valor(fila, 0), valor(fila, 1), valor(fila, 7), valor(fila, 8), valor(fila, 9), alerta, detalle});
    }
    private String valor(int fila, int columna) { Object v = Sesion.productos.getValueAt(fila, columna); return v == null ? "" : v.toString(); }
    private int entero(int fila, int columna) { try { return Integer.parseInt(valor(fila, columna)); } catch (Exception e) { return 0; } }
}
