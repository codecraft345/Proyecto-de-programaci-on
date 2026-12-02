package Paneles;

import java.awt.EventQueue;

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
	private JTextField txtVencimiento;
	private JTextField txtMarca;
	private JTextField txtBusqueda;
	private JTable tablaProductos;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductosPanel window = new ProductosPanel();
					window.frmIventarioProductos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ProductosPanel() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmIventarioProductos = new JFrame();
		frmIventarioProductos.setTitle("Inventario  Supermercado - Productos");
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
		
		JLabel UsuarioInv = new JLabel("None");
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
		
		JComboBox comboTipo = new JComboBox();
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
		
		JComboBox comboProveedor = new JComboBox();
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
		
		txtVencimiento = new JTextField();
		txtVencimiento.setColumns(10);
		txtVencimiento.setBounds(862, 60, 233, 26);
		panelDatosProductos.add(txtVencimiento);
		
		JComboBox comboCategoria = new JComboBox();
		comboCategoria.setBounds(862, 23, 233, 26);
		panelDatosProductos.add(comboCategoria);
		
		txtMarca = new JTextField();
		txtMarca.setColumns(10);
		txtMarca.setBounds(862, 97, 233, 26);
		panelDatosProductos.add(txtMarca);
		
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
		
		tablaProductos = new JTable();
		tablaProductos.setBounds(10, 322, 1105, 287);
		frmIventarioProductos.getContentPane().add(tablaProductos);
		
		JMenu MnPaginas = new JMenu("Paginas");
		MnPaginas.setBounds(0, 53, 117, 26);
		frmIventarioProductos.getContentPane().add(MnPaginas);
		
		JMenuItem mnItemProveedores = new JMenuItem("Proveedores");
		MnPaginas.add(mnItemProveedores);
		
		JMenuItem mnItemMovimientos = new JMenuItem("Movimientos");
		MnPaginas.add(mnItemMovimientos);
		
		JMenuItem mnItemAlertas = new JMenuItem("Alertas y Reportes");
		MnPaginas.add(mnItemAlertas);
	}

	public void mostrar() {
		// TODO Auto-generated method stub
		
	}
}
