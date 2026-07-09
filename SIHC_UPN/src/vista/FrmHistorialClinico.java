package vista;

import java.awt.Font;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import dao.HistorialClinicoDAO;
import dao.PacienteDAO;
import modelo.HistorialClinico;
import modelo.Paciente;

public class FrmHistorialClinico extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private HistorialClinicoDAO historialDAO;

    private PacienteDAO pacienteDAO;

    // PANEL
    //=========================================

    private JPanel panelDatos;

    // LABELS
    //=========================================

    private JLabel lblId;

    private JLabel lblPaciente;

    private JLabel lblDiagnostico;

    private JLabel lblTratamiento;

    private JLabel lblObservaciones;

    // TEXTFIELD
    //=========================================

    private JTextField txtIdHistorial;

    // COMBOBOX
    //=========================================

    private JComboBox<Paciente> cboPaciente;

    // TEXTAREA
    //=========================================

    private JTextArea txtDiagnostico;

    private JTextArea txtTratamiento;

    private JTextArea txtObservaciones;

    // SCROLL TEXTAREA
    //=========================================

    private JScrollPane scrollDiagnostico;

    private JScrollPane scrollTratamiento;

    private JScrollPane scrollObservaciones;

    // BOTONES
    //=========================================

    private JButton btnNuevo;

    private JButton btnGuardar;

    private JButton btnActualizar;

    private JButton btnEliminar;

    private JButton btnBuscar;

    private JButton btnLimpiar;

    // TABLA
    //=========================================

    private JTable tblHistoriales;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    //=========================================

    public FrmHistorialClinico() {

        historialDAO = new HistorialClinicoDAO();

        pacienteDAO = new PacienteDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarPacientes();

        cargarHistoriales();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Mantenimiento de Historial Clínico");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,980,650);

        getContentPane().setLayout(null);

    }
    
    // CONTROLES
    //=========================================

    private void inicializarControles() {

        // PANEL PRINCIPAL

        panelDatos = new JPanel();

        panelDatos.setBorder(
                new TitledBorder("Datos del Historial Clínico"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,920,300);

        getContentPane().add(panelDatos);

        // LABELS
        //=========================================

        lblId = new JLabel("ID");

        lblId.setBounds(30,35,80,25);

        panelDatos.add(lblId);



        lblPaciente = new JLabel("Paciente");

        lblPaciente.setBounds(30,80,80,25);

        panelDatos.add(lblPaciente);



        lblDiagnostico = new JLabel("Diagnóstico");

        lblDiagnostico.setBounds(30,125,100,25);

        panelDatos.add(lblDiagnostico);



        lblTratamiento = new JLabel("Tratamiento");

        lblTratamiento.setBounds(470,35,100,25);

        panelDatos.add(lblTratamiento);



        lblObservaciones = new JLabel("Observaciones");

        lblObservaciones.setBounds(470,165,120,25);

        panelDatos.add(lblObservaciones);

        // TEXTFIELD
        //=========================================

        txtIdHistorial = new JTextField();

        txtIdHistorial.setBounds(130,35,120,28);

        panelDatos.add(txtIdHistorial);

        // COMBOBOX
        //=========================================

        cboPaciente = new JComboBox<>();

        cboPaciente.setBounds(130,80,280,28);

        panelDatos.add(cboPaciente);

        // DIAGNÓSTICO
        //=========================================

        txtDiagnostico = new JTextArea();

        txtDiagnostico.setFont(
                new Font("Segoe UI",Font.PLAIN,13));

        txtDiagnostico.setLineWrap(true);

        txtDiagnostico.setWrapStyleWord(true);

        scrollDiagnostico =
                new JScrollPane(txtDiagnostico);

        scrollDiagnostico.setBounds(130,125,280,120);

        panelDatos.add(scrollDiagnostico);

        // TRATAMIENTO
        //=========================================

        txtTratamiento = new JTextArea();

        txtTratamiento.setFont(
                new Font("Segoe UI",Font.PLAIN,13));

        txtTratamiento.setLineWrap(true);

        txtTratamiento.setWrapStyleWord(true);

        scrollTratamiento =
                new JScrollPane(txtTratamiento);

        scrollTratamiento.setBounds(590,35,280,110);

        panelDatos.add(scrollTratamiento);

        // OBSERVACIONES
        //=========================================

        txtObservaciones = new JTextArea();

        txtObservaciones.setFont(
                new Font("Segoe UI",Font.PLAIN,13));

        txtObservaciones.setLineWrap(true);

        txtObservaciones.setWrapStyleWord(true);

        scrollObservaciones =
                new JScrollPane(txtObservaciones);

        scrollObservaciones.setBounds(590,165,280,80);

        panelDatos.add(scrollObservaciones);

        // BOTONES
        //=========================================

        btnNuevo = new JButton("Nuevo");

        btnNuevo.setBounds(20,340,120,35);

        getContentPane().add(btnNuevo);



        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(150,340,120,35);

        getContentPane().add(btnGuardar);



        btnActualizar = new JButton("Actualizar");

        btnActualizar.setBounds(280,340,120,35);

        getContentPane().add(btnActualizar);



        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(410,340,120,35);

        getContentPane().add(btnEliminar);



        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(540,340,120,35);

        getContentPane().add(btnLimpiar);



        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(270,35,120,28);

        panelDatos.add(btnBuscar);

    }

    // TABLA
    //=========================================

    private void crearTabla() {

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Paciente");

        modeloTabla.addColumn("Diagnóstico");

        modeloTabla.addColumn("Tratamiento");

        modeloTabla.addColumn("Observaciones");

        tblHistoriales = new JTable(modeloTabla);

        tblHistoriales.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblHistoriales.setRowHeight(24);

        tblHistoriales.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblHistoriales);

        scrollTabla.setBounds(20,390,920,200);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> limpiarCampos());

        btnGuardar.addActionListener(_ -> guardarHistorial());

        btnActualizar.addActionListener(_ -> actualizarHistorial());

        btnEliminar.addActionListener(_ -> eliminarHistorial());

        btnBuscar.addActionListener(_ -> buscarHistorial());

        btnLimpiar.addActionListener(_ -> limpiarCampos());

        tblHistoriales.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }

    // CARGAR PACIENTES
    //=========================================

    private void cargarPacientes() {

        cboPaciente.removeAllItems();

        List<Paciente> listaPacientes =
                pacienteDAO.listar();

        for (Paciente paciente : listaPacientes) {

            cboPaciente.addItem(paciente);

        }

    }

    // CARGAR HISTORIALES
    //=========================================

    private void cargarHistoriales() {

        modeloTabla.setRowCount(0);

        List<HistorialClinico> lista =
                historialDAO.listar();

        for (HistorialClinico historial : lista) {

            modeloTabla.addRow(new Object[] {

                    historial.getIdHistorial(),

                    historial.getPaciente(),

                    historial.getDiagnostico(),

                    historial.getTratamiento(),

                    historial.getObservaciones()

            });

        }

    }

    // LIMPIAR CAMPOS
    //=========================================

    private void limpiarCampos() {

        txtIdHistorial.setText("");

        txtDiagnostico.setText("");

        txtTratamiento.setText("");

        txtObservaciones.setText("");

        if (cboPaciente.getItemCount() > 0) {

            cboPaciente.setSelectedIndex(0);

        }

        txtIdHistorial.requestFocus();

    }

    // VALIDAR CAMPOS
    //=========================================

    private boolean validarCampos() {

        if (txtDiagnostico.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el diagnóstico.");

            txtDiagnostico.requestFocus();

            return false;

        }

        if (txtTratamiento.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el tratamiento.");

            txtTratamiento.requestFocus();

            return false;

        }

        return true;

    }

    // SELECCIONAR FILA
    //=========================================

    private void seleccionarFila() {

        int fila = tblHistoriales.getSelectedRow();

        if (fila == -1) {

            return;

        }

        txtIdHistorial.setText(

                modeloTabla.getValueAt(fila,0).toString());

        txtDiagnostico.setText(

                modeloTabla.getValueAt(fila,2).toString());

        txtTratamiento.setText(

                modeloTabla.getValueAt(fila,3).toString());

        txtObservaciones.setText(

                modeloTabla.getValueAt(fila,4).toString());

        Paciente pacienteSeleccionado =
                (Paciente) modeloTabla.getValueAt(fila,1);

        for (int i = 0; i < cboPaciente.getItemCount(); i++) {

            Paciente paciente = cboPaciente.getItemAt(i);

            if (paciente.getIdPaciente()
                    == pacienteSeleccionado.getIdPaciente()) {

                cboPaciente.setSelectedIndex(i);

                break;

            }

        }

    }
    
    // GUARDAR HISTORIAL CLÍNICO
    //=========================================

    private void guardarHistorial() {

        if (!validarCampos()) {

            return;

        }

        HistorialClinico historial =
                new HistorialClinico();

        historial.setPaciente(
                (Paciente) cboPaciente.getSelectedItem());

        historial.setDiagnostico(
                txtDiagnostico.getText());

        historial.setTratamiento(
                txtTratamiento.getText());

        historial.setObservaciones(
                txtObservaciones.getText());

        if (historialDAO.insertar(historial)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Historial clínico registrado correctamente.");

            cargarHistoriales();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo registrar el historial clínico.");

        }

    }

    // BUSCAR HISTORIAL CLÍNICO
    //=========================================

    private void buscarHistorial() {

        if (txtIdHistorial.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el ID del historial.");

            return;

        }

        int id = Integer.parseInt(

                txtIdHistorial.getText());

        HistorialClinico historial =
                historialDAO.buscar(id);

        if (historial == null) {

            JOptionPane.showMessageDialog(

                    this,

                    "Historial clínico no encontrado.");

            return;

        }

        txtDiagnostico.setText(

                historial.getDiagnostico());

        txtTratamiento.setText(

                historial.getTratamiento());

        txtObservaciones.setText(

                historial.getObservaciones());

        for (int i = 0; i < cboPaciente.getItemCount(); i++) {

            Paciente paciente =
                    cboPaciente.getItemAt(i);

            if (paciente.getIdPaciente()
                    == historial.getPaciente().getIdPaciente()) {

                cboPaciente.setSelectedIndex(i);

                break;

            }

        }

    }

    // ACTUALIZAR HISTORIAL CLÍNICO
    //=========================================

    private void actualizarHistorial() {

        if (!validarCampos()) {

            return;

        }

        if (txtIdHistorial.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un historial.");

            return;

        }

        HistorialClinico historial =
                new HistorialClinico();

        historial.setIdHistorial(

                Integer.parseInt(
                        txtIdHistorial.getText()));

        historial.setPaciente(

                (Paciente) cboPaciente.getSelectedItem());

        historial.setDiagnostico(

                txtDiagnostico.getText());

        historial.setTratamiento(

                txtTratamiento.getText());

        historial.setObservaciones(

                txtObservaciones.getText());

        if (historialDAO.actualizar(historial)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Historial clínico actualizado correctamente.");

            cargarHistoriales();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo actualizar el historial clínico.");

        }

    }

    // ELIMINAR HISTORIAL CLÍNICO
    //=========================================

    private void eliminarHistorial() {

        if (txtIdHistorial.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un historial.");

            return;

        }

        int opcion =
                JOptionPane.showConfirmDialog(

                        this,

                        "¿Desea eliminar el historial clínico?",

                        "Confirmación",

                        JOptionPane.YES_NO_OPTION);

        if (opcion != JOptionPane.YES_OPTION) {

            return;

        }

        int id =
                Integer.parseInt(
                        txtIdHistorial.getText());

        if (historialDAO.eliminar(id)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Historial clínico eliminado correctamente.");

            cargarHistoriales();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo eliminar el historial clínico.");

        }

    }

}

