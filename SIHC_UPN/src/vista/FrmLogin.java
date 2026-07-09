package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import dao.UsuarioDAO;
import modelo.Usuario;


public class FrmLogin extends JFrame {

    private static final long serialVersionUID = 1L;

    // PANEL PRINCIPAL

    private JPanel panelPrincipal;

    // ETIQUETAS

    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    // CAJAS DE TEXTO

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    // BOTONES

    private JButton btnIngresar;
    private JButton btnLimpiar;
    private JButton btnSalir;

    /**
     * Constructor
     */

    public FrmLogin() {

        inicializarFormulario();

        inicializarComponentes();
        
        registrarEventos();

    }

    /**
     * Configuración del JFrame
     */

    private void inicializarFormulario() {

        setTitle("Sistema de Gestión Clínica");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setBounds(100,100,600,420);

        setLocationRelativeTo(null);

        setResizable(false);

        panelPrincipal = new JPanel();

        panelPrincipal.setBorder(new EmptyBorder(10,10,10,10));

        panelPrincipal.setBackground(Color.WHITE);

        panelPrincipal.setLayout(null);

        setContentPane(panelPrincipal);

    }

    /**
     * Componentes del formulario
     */

    private void inicializarComponentes() {

        // TITULO
        //=========================================

        lblTitulo = new JLabel("UPN - SISTEMA GESTION CLÍNICA ");

        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Segoe UI",Font.BOLD,24));

        lblTitulo.setBounds(90,20,400,35);

        panelPrincipal.add(lblTitulo);

        // SUBTITULO
        //=========================================

        lblSubtitulo = new JLabel("Proyecto Final");

        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);

        lblSubtitulo.setFont(new Font("Segoe UI",Font.PLAIN,15));

        lblSubtitulo.setBounds(90,60,400,25);

        panelPrincipal.add(lblSubtitulo);

        // USUARIO
        //=========================================

        lblUsuario = new JLabel("Usuario");

        lblUsuario.setFont(new Font("Segoe UI",Font.BOLD,15));

        lblUsuario.setBounds(120,120,100,25);

        panelPrincipal.add(lblUsuario);

        txtUsuario = new JTextField();

        txtUsuario.setFont(new Font("Segoe UI",Font.PLAIN,14));

        txtUsuario.setBounds(120,150,340,35);

        panelPrincipal.add(txtUsuario);

        // PASSWORD
        //=========================================

        lblPassword = new JLabel("Contraseña");

        lblPassword.setFont(new Font("Segoe UI",Font.BOLD,15));

        lblPassword.setBounds(120,205,120,25);

        panelPrincipal.add(lblPassword);

        txtPassword = new JPasswordField();

        txtPassword.setFont(new Font("Segoe UI",Font.PLAIN,14));

        txtPassword.setBounds(120,235,340,35);

        panelPrincipal.add(txtPassword);

        // BOTONES
        //=========================================

        btnIngresar = new JButton("Ingresar");

        btnIngresar.setFont(new Font("Segoe UI",Font.BOLD,13));

        btnIngresar.setBounds(85,315,120,38);

        panelPrincipal.add(btnIngresar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setFont(new Font("Segoe UI",Font.BOLD,13));

        btnLimpiar.setBounds(235,315,120,38);

        panelPrincipal.add(btnLimpiar);

        btnSalir = new JButton("Salir");

        btnSalir.setFont(new Font("Segoe UI",Font.BOLD,13));

        btnSalir.setBounds(385,315,120,38);

        panelPrincipal.add(btnSalir);

    }

    /**
     * Registrar eventos de los botones
     */

    private void registrarEventos() {

        // BOTÓN INGRESAR

        btnIngresar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                iniciarSesion();

            }

        });

        // BOTÓN LIMPIAR

        btnLimpiar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                limpiarCampos();

            }

        });

        // BOTÓN SALIR

        btnSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                salirSistema();

            }

        });

    }
    
    /**
     * Limpiar cajas de texto
     */

    private void limpiarCampos() {

        txtUsuario.setText("");

        txtPassword.setText("");

        txtUsuario.requestFocus();

    }
    
    /**
     * Salir del sistema
     */

    private void salirSistema() {

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea salir del sistema?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            System.exit(0);

        }

    }
    
    /**
     * Validar inicio de sesión
     */

    private void iniciarSesion() {

        String username = txtUsuario.getText().trim();

        String password = String.valueOf(txtPassword.getPassword());

        // Validar campos vacíos

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el nombre de usuario.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);

            txtUsuario.requestFocus();

            return;

        }

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese la contraseña.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);

            txtPassword.requestFocus();

            return;

        }

        // VALIDAR LOGIN

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.validarLogin(username, password);

        if (usuario != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Bienvenido " + usuario.getUsername());

            FrmMenuPrincipal menu = new FrmMenuPrincipal();

            menu.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

            txtPassword.setText("");

            txtPassword.requestFocus();

        }

    }
       
}