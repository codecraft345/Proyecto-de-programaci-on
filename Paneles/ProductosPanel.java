package Paneles;

import java.awt.EventQueue;
import javax.swing.JScrollPane;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import javax.swing.table.DefaultTableModel;
import java.util.regex.Pattern;
import java.math.BigDecimal;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.border.LineBorder;
import java.awt.SystemColor;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class ProductosPanel {

    private JFrame frmIventarioProductos;
    private JTextField txtCodigo;
    private JTextField txtCompra;
    private JTextField txtStock;
    private JTextField txtNombre;
    private JTextField txtVenta;
    private JTextField txtMinimo;
    private JTextField textField_3;
    private JTextField textField_4;
    private JTextField txtBusqueda;
    private JTable tablaProductos;

    /**
     * Launch the application.
     * @wbp.parser.entryPoint
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new LoginPanel().mostrar();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     * @wbp.parser.entryPoint
     */
    public ProductosPanel() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    public void mostrar() {
        if (Sesion.usuario == null) {
            frmIventarioProductos.dispose();
            new LoginPanel().mostrar();
            return;
        }
        frmIventarioProductos.setVisible(true);
    }

    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frmIventarioProductos = new JFrame();
        frmIventarioProductos.setTitle("Inventario Supermercado - Productos");
        frmIventarioProductos.setBounds(100, 100, 1141, 661);
        frmIventarioProductos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmIventarioProductos.getContentPane().setLayout(null);

        JPanel panelProductos = new JPanel();
        panelProductos.setBounds(0, 0, 1125, 53);
        panelProductos.setBackground(new Color(255, 128, 128));
        frmIventarioProductos.getContentPane().add(panelProductos);
        panelProductos.setLayout(null);

        JLabel TituloProductos = new JLabel("Inventario Supermercado");
        TituloProductos.setFont(new Font("Yu Gothic", Font.BOLD, 26));
        TituloProductos.setBounds(92, 11, 334, 38);
        panelProductos.add(TituloProductos);

        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            }
        });
        btnCerrarSesion.setBounds(986, 13, 129, 31);
        panelProductos.add(btnCerrarSesion);
        btnCerrarSesion.addActionListener(e -> {
            Sesion.usuario = null;
            new LoginPanel().mostrar();
            frmIventarioProductos.dispose();
        });

        JLabel UsuarioInv = new JLabel(Sesion.usuario == null ? "Sin sesión" : Sesion.usuario);
        UsuarioInv.setBounds(871, 21, 105, 14);
        panelProductos.add(UsuarioInv);

        JLabel LabelDatosProductoss = new JLabel("Datos del producto");
        LabelDatosProductoss.setBackground(SystemColor.inactiveCaptionBorder);
        LabelDatosProductoss.setBounds(20, 90, 109, 14);
        frmIventarioProductos.getContentPane().add(LabelDatosProductoss);

        JPanel panelDatosProductos = new JPanel();
        panelDatosProductos.setBorder(new LineBorder(new Color(0, 0, 0)));
        panelDatosProductos.setBounds(10, 90, 1105, 186);
        frmIventarioProductos.getContentPane().add(panelDatosProductos);
        panelDatosProductos.setLayout(null);

        JLabel lblCodigo = new JLabel("Codigo:");
        lblCodigo.setBounds(10, 23, 83, 26);
        panelDatosProductos.add(lblCodigo);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(10, 60, 83, 26);
        panelDatosProductos.add(lblTipo);

        JLabel lblCompra = new JLabel("Precio compra:");
        lblCompra.setBounds(10, 97, 83, 26);
        panelDatosProductos.add(lblCompra);

        JLabel lblStock = new JLabel("Stock:");
        lblStock.setBounds(10, 134, 83, 26);
        panelDatosProductos.add(lblStock);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(89, 23, 192, 26);
        panelDatosProductos.add(txtCodigo);
        txtCodigo.setColumns(10);

        // Combo "Tipo": valores definidos en el documento (perecedero / no perecedero).
        JComboBox<String> comboTipo = new JComboBox<>();
        comboTipo.setEditable(true);
        comboTipo.addItem("Perecedero");
        comboTipo.addItem("No perecedero");
        comboTipo.setBounds(89, 60, 192, 26);
        panelDatosProductos.add(comboTipo);

        txtCompra = new JTextField();
        txtCompra.setColumns(10);
        txtCompra.setBounds(89, 97, 192, 26);
        panelDatosProductos.add(txtCompra);

        txtStock = new JTextField();
        txtStock.setColumns(10);
        txtStock.setBounds(89, 134, 192, 26);
        panelDatosProductos.add(txtStock);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(326, 23, 83, 26);
        panelDatosProductos.add(lblNombre);

        JLabel lblProveedor = new JLabel("Proveedor:");
        lblProveedor.setBounds(326, 60, 83, 26);
        panelDatosProductos.add(lblProveedor);

        JLabel lblVenta = new JLabel("Precio venta:");
        lblVenta.setBounds(326, 97, 83, 26);
        panelDatosProductos.add(lblVenta);

        JLabel lblMinimo = new JLabel("Stock minimo:");
        lblMinimo.setBounds(326, 134, 83, 26);
        panelDatosProductos.add(lblMinimo);

        txtNombre = new JTextField();
        txtNombre.setColumns(10);
        txtNombre.setBounds(398, 23, 192, 26);
        panelDatosProductos.add(txtNombre);

        // Combo "Proveedor": se carga con las empresas de la tabla de proveedores.
        JComboBox<String> comboProveedor = new JComboBox<>();
        comboProveedor.setEditable(true);
        for (int i = 0; i < Sesion.proveedores.getRowCount(); i++) comboProveedor.addItem(Sesion.proveedores.getValueAt(i, 2).toString());
        comboProveedor.setBounds(398, 60, 192, 26);
        panelDatosProductos.add(comboProveedor);

        txtVenta = new JTextField();
        txtVenta.setColumns(10);
        txtVenta.setBounds(398, 97, 192, 26);
        panelDatosProductos.add(txtVenta);

        txtMinimo = new JTextField();
        txtMinimo.setColumns(10);
        txtMinimo.setBounds(398, 134, 192, 26);
        panelDatosProductos.add(txtMinimo);

        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(634, 23, 83, 26);
        panelDatosProductos.add(lblCategoria);

        JLabel lblVence = new JLabel("Vence:");
        lblVence.setBounds(634, 60, 83, 26);
        panelDatosProductos.add(lblVence);

        JLabel lblMarca = new JLabel("Marca:");
        lblMarca.setBounds(634, 97, 83, 26);
        panelDatosProductos.add(lblMarca);

        textField_3 = new JTextField();
        textField_3.setColumns(10);
        textField_3.setBounds(862, 60, 233, 26);
        panelDatosProductos.add(textField_3);

        // Combo "Categoría": las 8 categorías del documento.
        JComboBox<String> comboTipo_1_1 = new JComboBox<>();
        comboTipo_1_1.setEditable(true);
        for (String categoria : new String[]{"Lácteos", "Carnes", "Frutas y vegetales", "Bebidas", "Granos", "Limpieza", "Panadería", "Higiene personal"}) comboTipo_1_1.addItem(categoria);
        comboTipo_1_1.setBounds(862, 23, 233, 26);
        panelDatosProductos.add(comboTipo_1_1);

        textField_4 = new JTextField();
        textField_4.setColumns(10);
        textField_4.setBounds(862, 97, 233, 26);
        panelDatosProductos.add(textField_4);

        JButton btnEliminarProduc = new JButton("Eliminar");
        btnEliminarProduc.setBounds(948, 134, 147, 32);
        panelDatosProductos.add(btnEliminarProduc);

        JButton btnGuardarProduc = new JButton("Guardar");
        btnGuardarProduc.setBounds(791, 136, 147, 32);
        panelDatosProductos.add(btnGuardarProduc);

        JButton btnNuevoProduc = new JButton("Nuevo");
        btnNuevoProduc.setBounds(634, 136, 147, 32);
        panelDatosProductos.add(btnNuevoProduc);

        JLabel lblBuscarPorNombre = new JLabel("Buscar por nombre o codigo:");
        lblBuscarPorNombre.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblBuscarPorNombre.setBackground(SystemColor.inactiveCaptionBorder);
        lblBuscarPorNombre.setBounds(20, 287, 195, 24);
        frmIventarioProductos.getContentPane().add(lblBuscarPorNombre);

        txtBusqueda = new JTextField();
        txtBusqueda.setBounds(228, 287, 327, 24);
        frmIventarioProductos.getContentPane().add(txtBusqueda);
        txtBusqueda.setColumns(10);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(575, 287, 109, 24);
        frmIventarioProductos.getContentPane().add(btnBuscar);

        JButton btnVerTodos = new JButton("Ver todos");
        btnVerTodos.setBounds(694, 287, 109, 24);
        frmIventarioProductos.getContentPane().add(btnVerTodos);

        tablaProductos = new JTable(Sesion.productos);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(Sesion.productos);
        tablaProductos.setRowSorter(sorter);
        Runnable limpiar = () -> {
            for (JTextField campo : new JTextField[]{txtCodigo, txtNombre, txtCompra, txtVenta, txtStock, txtMinimo, textField_3, textField_4}) campo.setText("");
            comboTipo.setSelectedItem(""); comboProveedor.setSelectedItem(""); comboTipo_1_1.setSelectedItem("");
            tablaProductos.clearSelection();
        };
        btnNuevoProduc.addActionListener(e -> limpiar.run());
        btnGuardarProduc.addActionListener(e -> {
            try {
                String codigo = txtCodigo.getText().trim(), nombre = txtNombre.getText().trim();
                if (codigo.isEmpty() || nombre.isEmpty()) throw new IllegalArgumentException("Complete código y nombre.");
                BigDecimal compra = new BigDecimal(txtCompra.getText().trim().replace(',', '.'));
                BigDecimal venta = new BigDecimal(txtVenta.getText().trim().replace(',', '.'));
                int stock = Integer.parseInt(txtStock.getText().trim()), minimo = Integer.parseInt(txtMinimo.getText().trim());
                if (compra.signum()<0 || venta.signum()<0 || stock<0 || minimo<0) throw new IllegalArgumentException("Los precios y existencias no pueden ser negativos.");
                Object[] fila = {codigo, nombre, comboTipo.getEditor().getItem(), comboTipo_1_1.getEditor().getItem(), comboProveedor.getEditor().getItem(), compra, venta, stock, minimo, textField_3.getText().trim(), textField_4.getText().trim()};
                int existente = -1;
                for (int i=0; i<Sesion.productos.getRowCount(); i++) if (codigo.equalsIgnoreCase(Sesion.productos.getValueAt(i,0).toString())) { existente=i; break; }
                if (existente >= 0) {
                    if (JOptionPane.showConfirmDialog(frmIventarioProductos,"¿Actualizar el producto existente?","Guardar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
                    for (int i=0;i<fila.length;i++) Sesion.productos.setValueAt(fila[i],existente,i);
                } else Sesion.productos.addRow(fila);
                limpiar.run();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(frmIventarioProductos,"Ingrese precios válidos y existencias enteras."); }
            catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(frmIventarioProductos,ex.getMessage()); }
        });
        btnEliminarProduc.addActionListener(e -> {
            int fila = tablaProductos.getSelectedRow();
            if (fila<0) { JOptionPane.showMessageDialog(frmIventarioProductos,"Seleccione un producto."); return; }
            if (JOptionPane.showConfirmDialog(frmIventarioProductos,"¿Eliminar producto?","Eliminar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
                Sesion.productos.removeRow(tablaProductos.convertRowIndexToModel(fila)); limpiar.run();
            }
        });
        btnBuscar.addActionListener(e -> sorter.setRowFilter(RowFilter.regexFilter("(?i)"+Pattern.quote(txtBusqueda.getText().trim()),0,1)));
        btnVerTodos.addActionListener(e -> { txtBusqueda.setText(""); sorter.setRowFilter(null); });
        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaProductos.getSelectedRow();
            if (e.getValueIsAdjusting() || fila<0) return;
            int i=tablaProductos.convertRowIndexToModel(fila);
            JTextField[] campos={txtCodigo,txtNombre,txtCompra,txtVenta,txtStock,txtMinimo,textField_3,textField_4};
            int[] columnas={0,1,5,6,7,8,9,10};
            for(int j=0;j<campos.length;j++) campos[j].setText(java.util.Objects.toString(Sesion.productos.getValueAt(i,columnas[j]),""));
            comboTipo.setSelectedItem(Sesion.productos.getValueAt(i,2)); comboTipo_1_1.setSelectedItem(Sesion.productos.getValueAt(i,3)); comboProveedor.setSelectedItem(Sesion.productos.getValueAt(i,4));
        });
        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.setBounds(10, 322, 1105, 287);
        frmIventarioProductos.getContentPane().add(scroll);

        JMenu MnPaginas = new JMenu("Paginas");
        JMenuBar barra = new JMenuBar();
        barra.setBounds(0, 53, 1125, 26);
        barra.add(MnPaginas);
        frmIventarioProductos.getContentPane().add(barra);

        JMenuItem mnItemProveedores = new JMenuItem("Proveedores");
        MnPaginas.add(mnItemProveedores);
        mnItemProveedores.addActionListener(e -> {
            new ProveedoresPanel().mostrar();
            frmIventarioProductos.dispose();
        });

        JMenuItem mnItemMovimientos = new JMenuItem("Movimientos");
        MnPaginas.add(mnItemMovimientos);

        JMenuItem mnItemAlertas = new JMenuItem("Alertas y Reportes");
        MnPaginas.add(mnItemAlertas);
        mnItemMovimientos.addActionListener(e -> { new MovimientosPanel().mostrar(); frmIventarioProductos.dispose(); });
        mnItemAlertas.addActionListener(e -> { new AlertasPanel().mostrar(); frmIventarioProductos.dispose(); });
    }
}
