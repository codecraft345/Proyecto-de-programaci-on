package Paneles;

import java.awt.EventQueue;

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

public class ProveedoresPanel {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProveedoresPanel window = new ProveedoresPanel();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ProveedoresPanel() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 1141, 661);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panelProductos = new JPanel();
		panelProductos.setLayout(null);
		panelProductos.setBackground(new Color(255, 128, 128));
		panelProductos.setBounds(0, 0, 1125, 53);
		frame.getContentPane().add(panelProductos);
		
		JLabel TituloProductos = new JLabel("Inventario Supermercado");
		TituloProductos.setFont(new Font("Yu Gothic", Font.BOLD, 26));
		TituloProductos.setBounds(92, 11, 334, 38);
		panelProductos.add(TituloProductos);
		
		JButton btnCerrarSesion = new JButton("Cerrar sesion");
		btnCerrarSesion.setBounds(986, 13, 129, 31);
		panelProductos.add(btnCerrarSesion);
		
		JLabel UsuarioInv = new JLabel("None");
		UsuarioInv.setBounds(871, 21, 105, 14);
		panelProductos.add(UsuarioInv);
		
		JLabel lblProveedoress = new JLabel("Datos del proveedor");
		lblProveedoress.setBackground(SystemColor.inactiveCaptionBorder);
		lblProveedoress.setBounds(20, 64, 125, 14);
		frame.getContentPane().add(lblProveedoress);
		
		JPanel panelDatosProductos = new JPanel();
		panelDatosProductos.setLayout(null);
		panelDatosProductos.setBorder(new LineBorder(new Color(0, 0, 0)));
		panelDatosProductos.setBounds(10, 64, 1105, 124);
		frame.getContentPane().add(panelDatosProductos);
	}
}
