package Paneles;

import java.awt.EventQueue;
import javax.swing.JOptionPane;
import java.util.Arrays;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JPasswordField;

public class LoginPanel {

    private JFrame frmInventarioSupermercado;
    private final JPanel PanelLogin = new JPanel();
    private JTextField Usuario;
    private JPasswordField passwordField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginPanel window = new LoginPanel();
                    window.frmInventarioSupermercado.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public LoginPanel() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    public void mostrar() {
        frmInventarioSupermercado.setVisible(true);
    }

    private void ingresar(boolean proveedores) {
        String usuario = Usuario.getText().trim();
        char[] clave = passwordField.getPassword();
        try {
            if (usuario.isEmpty() || clave.length == 0) {
                JOptionPane.showMessageDialog(frmInventarioSupermercado, "Complete usuario y contraseña.");
                return;
            }
            try {
                if (!Db.login(usuario, clave)) {
                    JOptionPane.showMessageDialog(frmInventarioSupermercado, "Credenciales incorrectas.");
                    return;
                }
            } catch (java.sql.SQLException ex) {
                JOptionPane.showMessageDialog(frmInventarioSupermercado, Db.mensaje(ex));
                return;
            }
            Sesion.usuario = usuario;
            if (proveedores) new ProveedoresPanel().mostrar();
            else new ProductosPanel().mostrar();
            frmInventarioSupermercado.dispose();
        } finally {
            Arrays.fill(clave, '\0');
            passwordField.setText("");
        }
    }

    private void initialize() {
        frmInventarioSupermercado = new JFrame();
        frmInventarioSupermercado.setTitle("Inventario Supermercado - Iniciar Sesion");
        frmInventarioSupermercado.setBounds(100, 100, 549, 425);
        frmInventarioSupermercado.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmInventarioSupermercado.getContentPane().setLayout(null);
        PanelLogin.setBackground(new Color(255, 128, 128));
        PanelLogin.setBounds(0, 0, 533, 82);
        frmInventarioSupermercado.getContentPane().add(PanelLogin);
        PanelLogin.setLayout(null);

        JLabel TituloLogin = new JLabel("Inventario Supermercado");
        TituloLogin.setFont(new Font("Yu Gothic", Font.BOLD, 27));
        TituloLogin.setBounds(98, 11, 337, 44);
        PanelLogin.add(TituloLogin);

        JLabel Desc_Invent = new JLabel("Control de productos y existencias");
        Desc_Invent.setFont(new Font("Yu Gothic", Font.PLAIN, 18));
        Desc_Invent.setBounds(98, 40, 302, 29);
        PanelLogin.add(Desc_Invent);

        JLabel LabelUsuario = new JLabel("Usuario");
        LabelUsuario.setFont(new Font("Tahoma", Font.PLAIN, 18));
        LabelUsuario.setBounds(56, 135, 65, 30);
        frmInventarioSupermercado.getContentPane().add(LabelUsuario);

        Usuario = new JTextField();
        Usuario.setBounds(141, 138, 319, 30);
        frmInventarioSupermercado.getContentPane().add(Usuario);
        Usuario.setColumns(10);

        JLabel LabelContrasena = new JLabel("Contraseña");
        LabelContrasena.setFont(new Font("Tahoma", Font.PLAIN, 18));
        LabelContrasena.setBounds(34, 215, 88, 30);
        frmInventarioSupermercado.getContentPane().add(LabelContrasena);

        JButton Ingreso = new JButton("Ingresar");
        Ingreso.setFont(new Font("Tahoma", Font.PLAIN, 20));
        Ingreso.setBounds(171, 292, 160, 33);
        Ingreso.addActionListener(e -> ingresar(false));
        frmInventarioSupermercado.getRootPane().setDefaultButton(Ingreso);
        frmInventarioSupermercado.getContentPane().add(Ingreso);

        passwordField = new JPasswordField();
        passwordField.setBounds(141, 218, 319, 30);
        frmInventarioSupermercado.getContentPane().add(passwordField);
    }
}
