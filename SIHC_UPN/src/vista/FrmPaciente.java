package vista;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import javax.swing.JOptionPane;

import dao.PacienteDAO;
import modelo.Paciente;

public class FrmPaciente extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // Panel

    private JPanel panelPrincipal;

    // Etiquetas

    private JLabel lblIdPaciente;
    private JLabel lblNombres;
    private JLabel lblApellidos;
    private JLabel lblDni;
    private JLabel lblTelefono;
    private JLabel lblDireccion;
    private JLabel lblFechaNacimiento;
    private JLabel lblGenero;

    // Cajas de texto

    private JTextField txtIdPaciente;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtDni;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JTextField txtFechaNacimiento;

    // Combo

    private JComboBox<String> cboGenero;

    // Botones

    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    // Tabla

    private JTable tblPacientes;

    private DefaultTableModel modeloTabla;
    
    // DAO

    private PacienteDAO dao = new PacienteDAO();

    public FrmPaciente() {

        inicializarFormulario();

        inicializarComponentes();
        
        registrarEventos();

        listarPacientes();

    }

    private void inicializarFormulario() {

        setTitle("Mantenimiento de Pacientes");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,980,650);

        panelPrincipal = new JPanel();

        panelPrincipal.setLayout(null);

        setContentPane(panelPrincipal);

    }

    private void inicializarComponentes() {

          // PANEL DATOS
        //-------------------------------------------------------

        JPanel panelDatos = new JPanel();

        panelDatos.setBorder(new TitledBorder("Datos del Paciente"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,930,250);

        panelPrincipal.add(panelDatos);

        // ID
        //-------------------------------------------------------

        lblIdPaciente = new JLabel("ID");

        lblIdPaciente.setBounds(20,35,80,25);

        panelDatos.add(lblIdPaciente);

        txtIdPaciente = new JTextField();

        txtIdPaciente.setBounds(100,35,80,25);

        txtIdPaciente.setEditable(true);

        panelDatos.add(txtIdPaciente);

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(200,35,100,25);

        panelDatos.add(btnBuscar);

        // NOMBRES
        //-------------------------------------------------------

        lblNombres = new JLabel("Nombres");

        lblNombres.setBounds(20,75,80,25);

        panelDatos.add(lblNombres);

        txtNombres = new JTextField();

        txtNombres.setBounds(100,75,300,25);

        panelDatos.add(txtNombres);

        // APELLIDOS
        //-------------------------------------------------------

        lblApellidos = new JLabel("Apellidos");

        lblApellidos.setBounds(20,110,80,25);

        panelDatos.add(lblApellidos);

        txtApellidos = new JTextField();

        txtApellidos.setBounds(100,110,300,25);

        panelDatos.add(txtApellidos);

        // DNI
        //-------------------------------------------------------

        lblDni = new JLabel("DNI");

        lblDni.setBounds(450,75,80,25);

        panelDatos.add(lblDni);

        txtDni = new JTextField();

        txtDni.setBounds(540,75,150,25);

        panelDatos.add(txtDni);

        // TELÉFONO
        //-------------------------------------------------------

        lblTelefono = new JLabel("Teléfono");

        lblTelefono.setBounds(450,110,80,25);

        panelDatos.add(lblTelefono);

        txtTelefono = new JTextField();

        txtTelefono.setBounds(540,110,150,25);

        panelDatos.add(txtTelefono);

        // DIRECCIÓN
        //-------------------------------------------------------

        lblDireccion = new JLabel("Dirección");

        lblDireccion.setBounds(20,150,80,25);

        panelDatos.add(lblDireccion);

        txtDireccion = new JTextField();

        txtDireccion.setBounds(100,150,590,25);

        panelDatos.add(txtDireccion);

        // FECHA
        //-------------------------------------------------------

        lblFechaNacimiento = new JLabel("Fecha Nac.");

        lblFechaNacimiento.setBounds(20,185,80,25);

        panelDatos.add(lblFechaNacimiento);

        txtFechaNacimiento = new JTextField();

        txtFechaNacimiento.setBounds(100,185,120,25);

        panelDatos.add(txtFechaNacimiento);

        // GÉNERO
        //-------------------------------------------------------

        lblGenero = new JLabel("Género");

        lblGenero.setBounds(280,185,60,25);

        panelDatos.add(lblGenero);

        cboGenero = new JComboBox<>();

        cboGenero.addItem("Masculino");

        cboGenero.addItem("Femenino");

        cboGenero.setBounds(350,185,150,25);

        panelDatos.add(cboGenero);

        // BOTONES
        //-------------------------------------------------------

        btnNuevo = new JButton("Nuevo");

        btnNuevo.setBounds(20,290,110,35);

        panelPrincipal.add(btnNuevo);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(150,290,110,35);

        panelPrincipal.add(btnGuardar);

        btnActualizar = new JButton("Actualizar");

        btnActualizar.setBounds(280,290,110,35);

        panelPrincipal.add(btnActualizar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(410,290,110,35);

        panelPrincipal.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(540,290,110,35);

        panelPrincipal.add(btnLimpiar);

        // TABLA
        //-------------------------------------------------------

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Nombres");

        modeloTabla.addColumn("Apellidos");

        modeloTabla.addColumn("DNI");

        modeloTabla.addColumn("Teléfono");

        modeloTabla.addColumn("Dirección");

        modeloTabla.addColumn("Fecha Nacimiento");

        modeloTabla.addColumn("Género");

        tblPacientes = new JTable(modeloTabla);
        tblPacientes.setRowHeight(24);

        tblPacientes.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS);

        tblPacientes.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tblPacientes);

        scroll.setBounds(20,350,930,220);

        panelPrincipal.add(scroll);

    }
    
    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> limpiarCampos());

        btnGuardar.addActionListener(_ -> guardarPaciente());

        btnActualizar.addActionListener(_ -> actualizarPaciente());

        btnEliminar.addActionListener(_ -> eliminarPaciente());

        btnBuscar.addActionListener(_ -> buscarPaciente());

        tblPacientes.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }
    
    private void limpiarCampos() {

        txtIdPaciente.setText("");

        txtNombres.setText("");

        txtApellidos.setText("");

        txtDni.setText("");

        txtTelefono.setText("");

        txtDireccion.setText("");

        txtFechaNacimiento.setText("");

        cboGenero.setSelectedIndex(0);

        tblPacientes.clearSelection();

        txtNombres.requestFocus();

    }
    
    private void listarPacientes() {

        modeloTabla.setRowCount(0);

        List<Paciente> lista = dao.listar();

        for (Paciente p : lista) {

            modeloTabla.addRow(new Object[] {

                    p.getIdPaciente(),

                    p.getNombres(),

                    p.getApellidos(),

                    p.getDni(),

                    p.getTelefono(),

                    p.getDireccion(),

                    p.getFechaNacimiento(),

                    p.getGenero()

            });

        }

    }
    
    private void seleccionarFila() {

        int fila = tblPacientes.getSelectedRow();

        if (fila == -1)
            return;

        txtIdPaciente.setText(
                modeloTabla.getValueAt(fila, 0).toString());

        txtNombres.setText(
                modeloTabla.getValueAt(fila, 1).toString());

        txtApellidos.setText(
                modeloTabla.getValueAt(fila, 2).toString());

        txtDni.setText(
                modeloTabla.getValueAt(fila, 3).toString());

        txtTelefono.setText(
                modeloTabla.getValueAt(fila, 4).toString());

        txtDireccion.setText(
                modeloTabla.getValueAt(fila, 5).toString());

        txtFechaNacimiento.setText(
                modeloTabla.getValueAt(fila, 6).toString());

        cboGenero.setSelectedItem(
                modeloTabla.getValueAt(fila, 7).toString());

    }
    
    private void guardarPaciente() {
    	
    	if (!validarCampos()) {

    	    return;

    	}

        try {

            Paciente paciente = new Paciente();

            paciente.setNombres(txtNombres.getText().trim());

            paciente.setApellidos(txtApellidos.getText().trim());

            paciente.setDni(txtDni.getText().trim());

            paciente.setTelefono(txtTelefono.getText().trim());

            paciente.setDireccion(txtDireccion.getText().trim());

            paciente.setFechaNacimiento(
                    java.time.LocalDate.parse(txtFechaNacimiento.getText()));

            paciente.setGenero(
                    cboGenero.getSelectedItem().toString());

            boolean registrado = dao.insertar(paciente);

            if (registrado) {

                JOptionPane.showMessageDialog(

                        this,

                        "Paciente registrado correctamente.");

                limpiarCampos();

                listarPacientes();

            } else {

                JOptionPane.showMessageDialog(

                        this,

                        "No se pudo registrar.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(

                    this,

                    "Error : " + e.getMessage());

        }

    }
    
    private void buscarPaciente() {

        try {

            if (txtIdPaciente.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(

                        this,

                        "Ingrese el ID del paciente.");

                txtIdPaciente.requestFocus();

                return;

            }

            int id = Integer.parseInt(txtIdPaciente.getText());

            Paciente paciente = dao.buscar(id);

            if (paciente != null) {

                txtNombres.setText(paciente.getNombres());

                txtApellidos.setText(paciente.getApellidos());

                txtDni.setText(paciente.getDni());

                txtTelefono.setText(paciente.getTelefono());

                txtDireccion.setText(paciente.getDireccion());

                txtFechaNacimiento.setText(
                        paciente.getFechaNacimiento().toString());

                cboGenero.setSelectedItem(
                        paciente.getGenero());

            } else {

                JOptionPane.showMessageDialog(

                        this,

                        "Paciente no encontrado.");

                limpiarCampos();

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(

                    this,

                    "El ID debe ser numérico.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(

                    this,

                    "Error: " + e.getMessage());

        }

    }
    
    private void actualizarPaciente() {
    	
    	if (!validarCampos()) {

    	    return;

    	}

        try {

            if (txtIdPaciente.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un paciente para actualizar.");

                return;
            }

            Paciente paciente = new Paciente();

            paciente.setIdPaciente(
                    Integer.parseInt(txtIdPaciente.getText()));

            paciente.setNombres(
                    txtNombres.getText().trim());

            paciente.setApellidos(
                    txtApellidos.getText().trim());

            paciente.setDni(
                    txtDni.getText().trim());

            paciente.setTelefono(
                    txtTelefono.getText().trim());

            paciente.setDireccion(
                    txtDireccion.getText().trim());

            paciente.setFechaNacimiento(
                    java.time.LocalDate.parse(
                            txtFechaNacimiento.getText()));

            paciente.setGenero(
                    cboGenero.getSelectedItem().toString());

            boolean actualizado = dao.actualizar(paciente);

            if (actualizado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Paciente actualizado correctamente.");

                listarPacientes();

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo actualizar el paciente.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error : " + e.getMessage());

        }

    }
    
    private void eliminarPaciente() {

        try {

            if (txtIdPaciente.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(

                        this,

                        "Seleccione un paciente para eliminar.");

                return;

            }

            int opcion = JOptionPane.showConfirmDialog(

                    this,

                    "¿Desea eliminar este paciente?",

                    "Confirmación",

                    JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {

                int id = Integer.parseInt(

                        txtIdPaciente.getText());

                boolean eliminado = dao.eliminar(id);

                if (eliminado) {

                    JOptionPane.showMessageDialog(

                            this,

                            "Paciente eliminado correctamente.");

                    listarPacientes();

                    limpiarCampos();

                } else {

                    JOptionPane.showMessageDialog(

                            this,

                            "No se pudo eliminar el paciente.");

                }

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(

                    this,

                    "Error : " + e.getMessage());

        }

    }
    
    private boolean validarCampos() {

        if (txtNombres.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese los nombres.");

            txtNombres.requestFocus();

            return false;

        }

        if (txtApellidos.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese los apellidos.");

            txtApellidos.requestFocus();

            return false;

        }

        if (txtDni.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el DNI.");

            txtDni.requestFocus();

            return false;

        }

        if (!txtDni.getText().matches("\\d{8}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "El DNI debe contener 8 dígitos.");

            txtDni.requestFocus();

            return false;

        }

        if (txtTelefono.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el teléfono.");

            txtTelefono.requestFocus();

            return false;

        }

        if (!txtTelefono.getText().matches("\\d{9}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "El teléfono debe contener 9 dígitos.");

            txtTelefono.requestFocus();

            return false;

        }

        if (txtDireccion.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese la dirección.");

            txtDireccion.requestFocus();

            return false;

        }

        if (txtFechaNacimiento.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese la fecha de nacimiento.");

            txtFechaNacimiento.requestFocus();

            return false;

        }

        return true;

    }
   
   
}