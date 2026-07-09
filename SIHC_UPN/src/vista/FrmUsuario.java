package vista;

import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import dao.UsuarioDAO;
import modelo.Usuario;

public class FrmUsuario extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    
    private UsuarioDAO dao = new UsuarioDAO();

    // PANEL
    
    private JPanel panelDatos;

    // LABELS
    
    private JLabel lblIdUsuario;
    private JLabel lblUsuario;
    private JLabel lblClave;
    private JLabel lblRol;
    
    // TEXTFIELDS
    
    private JTextField txtIdUsuario;
    private JTextField txtUsuario;
    private JTextField txtClave;

    // COMBOBOX
    
    private JComboBox<String> cboRol;

    // BOTONES
    
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    // TABLA
    
    private JTable tblUsuarios;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
   
    public FrmUsuario() {

        inicializarFormulario();

        inicializarComponentes();

        registrarEventos();

        listarUsuarios();

    }

    // FORMULARIO
    
    private void inicializarFormulario() {

        setTitle("Mantenimiento de Usuarios");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,900,600);

        getContentPane().setLayout(null);

    }

    // COMPONENTES
   
    private void inicializarComponentes() {

        // PANEL
        //--------------------------------------------------

        panelDatos = new JPanel();

        panelDatos.setBorder(

                BorderFactory.createTitledBorder(
                        "Datos del Usuario"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,840,180);

        getContentPane().add(panelDatos);

         // ID
        //--------------------------------------------------

        lblIdUsuario = new JLabel("ID");

        lblIdUsuario.setBounds(30,35,80,25);

        panelDatos.add(lblIdUsuario);

        txtIdUsuario = new JTextField();

        txtIdUsuario.setBounds(110,35,80,25);

        txtIdUsuario.setEditable(false);

        panelDatos.add(txtIdUsuario);

        // BUSCAR
        //--------------------------------------------------

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(220,35,110,25);

        panelDatos.add(btnBuscar);

        // USUARIO
        //--------------------------------------------------

        lblUsuario = new JLabel("Usuario");

        lblUsuario.setBounds(30,80,80,25);

        panelDatos.add(lblUsuario);

        txtUsuario = new JTextField();

        txtUsuario.setBounds(110,80,250,25);

        panelDatos.add(txtUsuario);

        // CLAVE
        //--------------------------------------------------

        lblClave = new JLabel("Clave");

        lblClave.setBounds(400,80,80,25);

        panelDatos.add(lblClave);

        txtClave = new JTextField();

        txtClave.setBounds(470,80,250,25);

        panelDatos.add(txtClave);

        // ROL
        //--------------------------------------------------

        lblRol = new JLabel("Rol");

        lblRol.setBounds(30,125,80,25);

        panelDatos.add(lblRol);

        cboRol = new JComboBox<>();

        cboRol.addItem("Administrador");
        cboRol.addItem("Recepcionista");
        cboRol.addItem("Médico");

        cboRol.setBounds(110,125,250,25);

        panelDatos.add(cboRol);

        // BOTONES
        //--------------------------------------------------

        btnNuevo = new JButton("Nuevo");
        btnNuevo.setBounds(20,220,120,35);
        getContentPane().add(btnNuevo);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150,220,120,35);
        getContentPane().add(btnGuardar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(280,220,120,35);
        getContentPane().add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(410,220,120,35);
        getContentPane().add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(540,220,120,35);
        getContentPane().add(btnLimpiar);

        // TABLA
        //--------------------------------------------------

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Clave");
        modeloTabla.addColumn("Rol");

        tblUsuarios = new JTable(modeloTabla);

        tblUsuarios.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblUsuarios.setRowHeight(24);

        tblUsuarios.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblUsuarios);

        scrollTabla.setBounds(20,280,840,240);

        getContentPane().add(scrollTabla);

    }

    
    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> {

            limpiarCampos();

            txtUsuario.requestFocus();

        });

        btnGuardar.addActionListener(_ -> guardarUsuario());

        btnBuscar.addActionListener(_ -> buscarUsuario());

        btnActualizar.addActionListener(_ -> actualizarUsuario());

        btnEliminar.addActionListener(_ -> eliminarUsuario());

        btnLimpiar.addActionListener(_ -> limpiarCampos());

        tblUsuarios.getSelectionModel().addListSelectionListener(_ -> {

            if (!tblUsuarios.getSelectionModel().getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }

    private void listarUsuarios() {

        modeloTabla.setRowCount(0);

        List<Usuario> lista = dao.listar();

        for (Usuario usuario : lista) {

        	modeloTabla.addRow(new Object[] {

        	        usuario.getIdUsuario(),

        	        usuario.getUsername(),

        	        usuario.getPassword(),

        	        usuario.getRol()

        	});

        }

    }

    private void limpiarCampos() {

        txtIdUsuario.setText("");

        txtUsuario.setText("");

        txtClave.setText("");

        cboRol.setSelectedIndex(0);

        tblUsuarios.clearSelection();

    }

    private boolean validarCampos() {

        if (txtUsuario.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el nombre del usuario.");

            txtUsuario.requestFocus();

            return false;

        }

        if (txtClave.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese la contraseña.");

            txtClave.requestFocus();

            return false;

        }

        return true;

    }

    private void guardarUsuario() {

        if (!validarCampos()) {

            return;

        }

        Usuario usuario = new Usuario();

        usuario.setUsername(
                txtUsuario.getText().trim());

        usuario.setPassword(
                txtClave.getText().trim());

        usuario.setRol(
                cboRol.getSelectedItem().toString());

        // Verificar si el usuario ya existe

        if (dao.existeUsuario(usuario.getUsername())) {

            JOptionPane.showMessageDialog(

                    this,

                    "El nombre de usuario ya existe.\nIngrese otro diferente.");

            txtUsuario.requestFocus();

            txtUsuario.selectAll();

            return;

        }

        boolean registrado = dao.insertar(usuario);

        if (registrado) {

            JOptionPane.showMessageDialog(

                    this,

                    "Usuario registrado correctamente.");

            listarUsuarios();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible registrar el usuario.");

        }

    }

    private void buscarUsuario() {

        if (txtIdUsuario.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el ID del usuario.");

            txtIdUsuario.requestFocus();

            return;

        }

        int id = Integer.parseInt(

                txtIdUsuario.getText());

        Usuario usuario = dao.buscar(id);

        if (usuario != null) {

        	txtUsuario.setText(

        	        usuario.getUsername());

        	txtClave.setText(

        	        usuario.getPassword());

            cboRol.setSelectedItem(

                    usuario.getRol());

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "Usuario no encontrado.");

        }

    }

    private void actualizarUsuario() {

        if (txtIdUsuario.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un usuario.");

            return;

        }

        if (!validarCampos()) {

            return;

        }

        Usuario usuario = new Usuario();

        usuario.setIdUsuario(

                Integer.parseInt(

                        txtIdUsuario.getText()));

        usuario.setUsername(

                txtUsuario.getText().trim());

        usuario.setPassword(

                txtClave.getText().trim());

        usuario.setRol(

                cboRol.getSelectedItem().toString());

        boolean actualizado = dao.actualizar(usuario);

        if (actualizado) {

            JOptionPane.showMessageDialog(

                    this,

                    "Usuario actualizado correctamente.");

            listarUsuarios();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible actualizar el usuario.");

        }

    }

    private void eliminarUsuario() {

        if (txtIdUsuario.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un usuario.");

            return;

        }

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea eliminar el usuario?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion != JOptionPane.YES_OPTION) {

            return;

        }

        boolean eliminado = dao.eliminar(

                Integer.parseInt(

                        txtIdUsuario.getText()));

        if (eliminado) {

            JOptionPane.showMessageDialog(

                    this,

                    "Usuario eliminado correctamente.");

            listarUsuarios();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible eliminar el usuario.");

        }

    }

    private void seleccionarFila() {

        int fila = tblUsuarios.getSelectedRow();

        if (fila == -1) {

            return;

        }

        txtIdUsuario.setText(

                modeloTabla.getValueAt(fila,0).toString());

        txtUsuario.setText(

                modeloTabla.getValueAt(fila,1).toString());

        txtClave.setText(

                modeloTabla.getValueAt(fila,2).toString());

        cboRol.setSelectedItem(

                modeloTabla.getValueAt(fila,3).toString());

    }

}