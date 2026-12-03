package Paneles;

import java.awt.EventQueue;
import javax.swing.JScrollPane;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import javax.swing.table.DefaultTableModel;
import java.util.regex.Pattern;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.SystemColor;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class ProveedoresPanel {

    private JFrame frmInventarioSupermercado;
    private JTextField txtContacto;
    private JTextField txtTelefono;
    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField txtBuscadorProvee;
    private JTable table;

    /**
     * Launch the application.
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
    public ProveedoresPanel() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    public void mostrar() {
        if (Sesion.usuario == null) {
            frmInventarioSupermercado.dispose();
            new LoginPanel().mostrar();
            return;
        }
        frmInventarioSupermercado.setVisible(true);
    }

    private void initialize() {
        frmInventarioSupermercado = new JFrame();
        frmInventarioSupermercado.setTitle("Inventario Supermercado - Proveedores");
        frmInventarioSupermercado.setBounds(100, 100, 1141, 661);
        frmInventarioSupermercado.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmInventarioSupermercado.getContentPane().setLayout(null);

        JPanel panelProductos = new JPanel();
        panelProductos.setLayout(null);
        panelProductos.setBackground(new Color(255, 128, 128));
        panelProductos.setBounds(0, 0, 1125, 53);
        frmInventarioSupermercado.getContentPane().add(panelProductos);

        JLabel TituloProductos = new JLabel("Inventario Supermercado");
        TituloProductos.setFont(new Font("Yu Gothic", Font.BOLD, 26));
        TituloProductos.setBounds(92, 11, 334, 38);
        panelProductos.add(TituloProductos);

        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.setBounds(986, 13, 129, 31);
        panelProductos.add(btnCerrarSesion);
        btnCerrarSesion.addActionListener(e -> {
            Sesion.usuario = null;
            new LoginPanel().mostrar();
            frmInventarioSupermercado.dispose();
        });

        JLabel UsuarioInv = new JLabel(Sesion.usuario == null ? "Sin sesión" : Sesion.usuario);
        UsuarioInv.setBounds(871, 21, 105, 14);
        panelProductos.add(UsuarioInv);

        JPanel panelDatosProveedores = new JPanel();
        panelDatosProveedores.setLayout(null);
        panelDatosProveedores.setBorder(new LineBorder(new Color(0, 0, 0)));
        panelDatosProveedores.setBounds(10, 90, 1105, 124);
        frmInventarioSupermercado.getContentPane().add(panelDatosProveedores);

        JLabel lblContacto = new JLabel("Contacto:");
        lblContacto.setBounds(10, 28, 68, 21);
        panelDatosProveedores.add(lblContacto);

        JLabel lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(10, 73, 68, 21);
        panelDatosProveedores.add(lblTelefono);

        txtContacto = new JTextField();
        txtContacto.setBounds(91, 28, 215, 21);
        panelDatosProveedores.add(txtContacto);
        txtContacto.setColumns(10);

        txtTelefono = new JTextField();
        txtTelefono.setColumns(10);
        txtTelefono.setBounds(88, 73, 215, 21);
        panelDatosProveedores.add(txtTelefono);

        JLabel lblEmpresa = new JLabel("Empresa:");
        lblEmpresa.setBounds(393, 28, 68, 21);
        panelDatosProveedores.add(lblEmpresa);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(393, 73, 68, 21);
        panelDatosProveedores.add(lblEmail);

        textField = new JTextField();
        textField.setColumns(10);
        textField.setBounds(474, 28, 215, 21);
        panelDatosProveedores.add(textField);

        textField_1 = new JTextField();
        textField_1.setColumns(10);
        textField_1.setBounds(471, 73, 215, 21);
        panelDatosProveedores.add(textField_1);

        JLabel lblRNC = new JLabel("RNC:");
        lblRNC.setBounds(799, 28, 68, 21);
        panelDatosProveedores.add(lblRNC);

        textField_2 = new JTextField();
        textField_2.setColumns(10);
        textField_2.setBounds(880, 28, 215, 21);
        panelDatosProveedores.add(textField_2);

        JButton btnNewButton = new JButton("Eliminar");
        btnNewButton.setBounds(983, 73, 112, 29);
        panelDatosProveedores.add(btnNewButton);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(861, 73, 112, 29);
        panelDatosProveedores.add(btnGuardar);

        JButton btnNewButton_2 = new JButton("Nuevo");
        btnNewButton_2.setBounds(739, 73, 112, 29);
        panelDatosProveedores.add(btnNewButton_2);

        JLabel lblProveedoress = new JLabel("Datos del proveedor");
        lblProveedoress.setBounds(10, 3, 125, 14);
        panelDatosProveedores.add(lblProveedoress);
        lblProveedoress.setBackground(SystemColor.inactiveCaptionBorder);

        JLabel lblBuscarProvee = new JLabel("Buscar:");
        lblBuscarProvee.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblBuscarProvee.setBackground(SystemColor.inactiveCaptionBorder);
        lblBuscarProvee.setBounds(20, 225, 70, 24);
        frmInventarioSupermercado.getContentPane().add(lblBuscarProvee);

        txtBuscadorProvee = new JTextField();
        txtBuscadorProvee.setColumns(10);
        txtBuscadorProvee.setBounds(100, 225, 327, 24);
        frmInventarioSupermercado.getContentPane().add(txtBuscadorProvee);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(447, 225, 109, 24);
        frmInventarioSupermercado.getContentPane().add(btnBuscar);

        table = new JTable(Sesion.proveedores);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(Sesion.proveedores);
        table.setRowSorter(sorter);
        JTextField[] campos = {txtContacto, txtTelefono, textField, textField_1, textField_2};
        Runnable limpiar = () -> { for (JTextField campo : campos) campo.setText(""); table.clearSelection(); };
        btnNewButton_2.addActionListener(e -> limpiar.run());
        btnGuardar.addActionListener(e -> {
            Object[] fila = new Object[campos.length];
            for(int i=0;i<campos.length;i++) fila[i]=campos[i].getText().trim();
            if (fila[2].toString().isEmpty() || fila[4].toString().isEmpty()) { JOptionPane.showMessageDialog(frmInventarioSupermercado,"Complete empresa y RNC."); return; }
            int existente=-1;
            for(int i=0;i<Sesion.proveedores.getRowCount();i++) if(fila[4].equals(Sesion.proveedores.getValueAt(i,4))) { existente=i; break; }
            if(existente>=0) {
                if(JOptionPane.showConfirmDialog(frmInventarioSupermercado,"¿Actualizar proveedor existente?","Guardar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
                for(int i=0;i<fila.length;i++) Sesion.proveedores.setValueAt(fila[i],existente,i);
            } else Sesion.proveedores.addRow(fila);
            limpiar.run();
        });
        btnNewButton.addActionListener(e -> {
            int fila=table.getSelectedRow();
            if(fila<0) { JOptionPane.showMessageDialog(frmInventarioSupermercado,"Seleccione un proveedor."); return; }
            if(JOptionPane.showConfirmDialog(frmInventarioSupermercado,"¿Eliminar proveedor?","Eliminar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
                Sesion.proveedores.removeRow(table.convertRowIndexToModel(fila)); limpiar.run();
            }
        });
        btnBuscar.addActionListener(e -> sorter.setRowFilter(RowFilter.regexFilter("(?i)"+Pattern.quote(txtBuscadorProvee.getText().trim()))));
        table.getSelectionModel().addListSelectionListener(e -> {
            int fila=table.getSelectedRow();
            if(e.getValueIsAdjusting() || fila<0) return;
            int i=table.convertRowIndexToModel(fila);
            for(int j=0;j<campos.length;j++) campos[j].setText(java.util.Objects.toString(Sesion.proveedores.getValueAt(i,j),""));
        });
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(10, 260, 1105, 351);
        frmInventarioSupermercado.getContentPane().add(scroll);

        JMenu MnPaginas = new JMenu("Paginas");
        JMenuBar barra = new JMenuBar();
        barra.setBounds(0, 53, 1125, 26);
        barra.add(MnPaginas);
        frmInventarioSupermercado.getContentPane().add(barra);

        JMenuItem mnItemProductos = new JMenuItem("Productos");
        MnPaginas.add(mnItemProductos);
        mnItemProductos.addActionListener(e -> {
            new ProductosPanel().mostrar();
            frmInventarioSupermercado.dispose();
        });

        JMenuItem mnItemMovimientos = new JMenuItem("Movimientos");
        MnPaginas.add(mnItemMovimientos);

        JMenuItem mnItemAlertas = new JMenuItem("Alertas y Reportes");
        MnPaginas.add(mnItemAlertas);
        mnItemMovimientos.addActionListener(e -> { new MovimientosPanel().mostrar(); frmInventarioSupermercado.dispose(); });
        mnItemAlertas.addActionListener(e -> { new AlertasPanel().mostrar(); frmInventarioSupermercado.dispose(); });
    }
}
