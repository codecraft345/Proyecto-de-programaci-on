package Paneles;

import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Pantalla para registrar y consultar entradas y salidas del inventario. */
public class MovimientosPanel {
    private JFrame frame;
    private JComboBox<String> cmbProducto;
    private JComboBox<String> cmbTipo;
    private JTextField txtCantidad;
    private JTextField txtMotivo;
    private JTable tabla;

    public MovimientosPanel() { initialize(); }

    public void mostrar() {
        if (Sesion.usuario == null) { frame.dispose(); new LoginPanel().mostrar(); return; }
        try { Db.cargarProductos(); Db.cargarMovimientos(); }
        catch (SQLException ex) { JOptionPane.showMessageDialog(frame, Db.mensaje(ex)); }
        actualizarProductos();
        frame.setVisible(true);
    }

    private void actualizarProductos() {
        String seleccionado = (String) cmbProducto.getSelectedItem();
        cmbProducto.removeAllItems();
        for (int i = 0; i < Sesion.productos.getRowCount(); i++) {
            cmbProducto.addItem(Sesion.productos.getValueAt(i, 0) + " - " + Sesion.productos.getValueAt(i, 1));
        }
        if (seleccionado != null) cmbProducto.setSelectedItem(seleccionado);
    }

    private void initialize() {
        frame = new JFrame("Inventario Supermercado - Movimientos");
        frame.setBounds(100, 100, 1141, 661);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel encabezado = new JPanel(null);
        encabezado.setBackground(new Color(255, 128, 128));
        encabezado.setBounds(0, 0, 1125, 53);
        frame.getContentPane().add(encabezado);
        JLabel titulo = new JLabel("Inventario Supermercado - Movimientos");
        titulo.setFont(new Font("Yu Gothic", Font.BOLD, 24));
        titulo.setBounds(35, 9, 570, 38);
        encabezado.add(titulo);
        JLabel usuario = new JLabel(Sesion.usuario == null ? "Sin sesión" : Sesion.usuario);
        usuario.setBounds(871, 21, 105, 14); encabezado.add(usuario);
        JButton cerrar = new JButton("Cerrar sesión");
        cerrar.setBounds(986, 13, 129, 31); encabezado.add(cerrar);
        cerrar.addActionListener(e -> { Sesion.usuario = null; new LoginPanel().mostrar(); frame.dispose(); });

        JMenuBar barra = new JMenuBar(); barra.setBounds(0, 53, 1125, 26); frame.getContentPane().add(barra);
        JMenu paginas = new JMenu("Páginas"); barra.add(paginas);
        JMenuItem productos = new JMenuItem("Productos"); paginas.add(productos);
        productos.addActionListener(e -> { new ProductosPanel().mostrar(); frame.dispose(); });
        JMenuItem proveedores = new JMenuItem("Proveedores"); paginas.add(proveedores);
        proveedores.addActionListener(e -> { new ProveedoresPanel().mostrar(); frame.dispose(); });
        JMenuItem alertas = new JMenuItem("Alertas y Reportes"); paginas.add(alertas);
        alertas.addActionListener(e -> { new AlertasPanel().mostrar(); frame.dispose(); });

        JPanel formulario = new JPanel(null);
        formulario.setBorder(BorderFactory.createTitledBorder("Registrar movimiento"));
        formulario.setBounds(10, 94, 1105, 145); frame.getContentPane().add(formulario);
        formulario.add(etiqueta("Producto:", 15, 28));
        cmbProducto = new JComboBox<>(); cmbProducto.setBounds(95, 28, 300, 25); formulario.add(cmbProducto);
        formulario.add(etiqueta("Tipo:", 430, 28));
        cmbTipo = new JComboBox<>(new String[]{"Entrada", "Salida", "Merma"}); cmbTipo.setBounds(485, 28, 150, 25); formulario.add(cmbTipo);
        formulario.add(etiqueta("Cantidad:", 670, 28));
        txtCantidad = new JTextField(); txtCantidad.setBounds(745, 28, 120, 25); formulario.add(txtCantidad);
        formulario.add(etiqueta("Motivo:", 15, 76));
        txtMotivo = new JTextField(); txtMotivo.setBounds(95, 76, 540, 25); formulario.add(txtMotivo);
        JButton registrar = new JButton("Registrar movimiento"); registrar.setBounds(745, 72, 190, 32); formulario.add(registrar);
        JButton limpiar = new JButton("Limpiar"); limpiar.setBounds(945, 72, 120, 32); formulario.add(limpiar);
        limpiar.addActionListener(e -> { txtCantidad.setText(""); txtMotivo.setText(""); cmbTipo.setSelectedIndex(0); });

        tabla = new JTable(Sesion.movimientos);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(Sesion.movimientos); tabla.setRowSorter(sorter);
        JScrollPane scroll = new JScrollPane(tabla); scroll.setBounds(10, 260, 1105, 349); frame.getContentPane().add(scroll);
        JLabel historial = new JLabel("Historial de movimientos"); historial.setFont(new Font("Tahoma", Font.BOLD, 16)); historial.setBounds(15, 238, 300, 20); frame.getContentPane().add(historial);

        registrar.addActionListener(e -> registrarMovimiento());
    }

    private JLabel etiqueta(String texto, int x, int y) { JLabel l = new JLabel(texto); l.setBounds(x, y, 100, 25); return l; }

    private void registrarMovimiento() {
        try {
            if (cmbProducto.getSelectedItem() == null) { JOptionPane.showMessageDialog(frame, "Primero registre o seleccione un producto."); return; }
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) { JOptionPane.showMessageDialog(frame, "La cantidad debe ser mayor que cero."); return; }
            String codigo = cmbProducto.getSelectedItem().toString().split(" - ", 2)[0];
            int fila = -1;
            for (int i = 0; i < Sesion.productos.getRowCount(); i++) if (codigo.equals(Sesion.productos.getValueAt(i, 0).toString())) { fila = i; break; }
            if (fila < 0) { JOptionPane.showMessageDialog(frame, "No se encontró el producto."); return; }
            int stock = Integer.parseInt(Sesion.productos.getValueAt(fila, 7).toString());
            String tipo = cmbTipo.getSelectedItem().toString();
            if (!tipo.equals("Entrada") && cantidad > stock) { JOptionPane.showMessageDialog(frame, "No hay existencias suficientes. Stock actual: " + stock); return; }
            int productoId = (Integer) Sesion.productos.getValueAt(fila, 11);
            int nuevoStock = Db.registrarMovimiento(productoId, Sesion.empleadoId, tipo, cantidad, txtMotivo.getText().trim());
            Db.cargarProductos();
            Db.cargarMovimientos();
            actualizarProductos();
            JOptionPane.showMessageDialog(frame, "Movimiento registrado. Nuevo stock: " + nuevoStock);
            txtCantidad.setText(""); txtMotivo.setText("");
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(frame, "Ingrese una cantidad entera válida."); }
        catch (SQLException ex) { JOptionPane.showMessageDialog(frame, Db.mensaje(ex)); }
    }
}
