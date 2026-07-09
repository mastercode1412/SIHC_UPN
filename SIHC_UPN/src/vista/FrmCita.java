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

import dao.CitaDAO;
import dao.MedicoDAO;
import dao.PacienteDAO;

import modelo.Cita;
import modelo.Medico;
import modelo.Paciente;

public class FrmCita extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    
    private CitaDAO dao = new CitaDAO();

    private PacienteDAO pacienteDAO = new PacienteDAO();

    private MedicoDAO medicoDAO = new MedicoDAO();

    // PANEL
    
    private JPanel panelDatos;

    // LABELS
    
    private JLabel lblIdCita;
    private JLabel lblPaciente;
    private JLabel lblMedico;
    private JLabel lblFecha;
    private JLabel lblHora;
    private JLabel lblEstado;

    // TEXTFIELDS
    
    private JTextField txtIdCita;
    private JTextField txtFecha;
    private JTextField txtHora;

    // COMBOBOX
    
    private JComboBox<Paciente> cboPaciente;

    private JComboBox<Medico> cboMedico;

    private JComboBox<String> cboEstado;

    // BOTONES
    
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    // TABLA
    
    private JTable tblCitas;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    
    public FrmCita() {

        inicializarFormulario();

        inicializarComponentes();

        cargarPacientes();

        cargarMedicos();

        registrarEventos();

        listarCitas();

    }

    // FORMULARIO
    
    private void inicializarFormulario() {

        setTitle("Mantenimiento de Citas");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,980,650);

        getContentPane().setLayout(null);

    }

    // COMPONENTES
    
    private void inicializarComponentes() {

         // PANEL
        
        panelDatos = new JPanel();

        panelDatos.setBorder(

                BorderFactory.createTitledBorder(
                        "Datos de la Cita"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,920,220);

        getContentPane().add(panelDatos);

        // ID
        
        lblIdCita = new JLabel("ID");

        lblIdCita.setBounds(30,35,90,25);

        panelDatos.add(lblIdCita);

        txtIdCita = new JTextField();

        txtIdCita.setBounds(120,35,80,25);

        txtIdCita.setEditable(false);

        panelDatos.add(txtIdCita);

        // BUSCAR
        
        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(220,35,110,25);

        panelDatos.add(btnBuscar);

        // PACIENTE
        
        lblPaciente = new JLabel("Paciente");

        lblPaciente.setBounds(30,80,90,25);

        panelDatos.add(lblPaciente);

        cboPaciente = new JComboBox<>();

        cboPaciente.setBounds(120,80,320,25);

        panelDatos.add(cboPaciente);

        // MÉDICO
        
        lblMedico = new JLabel("Médico");

        lblMedico.setBounds(470,80,80,25);

        panelDatos.add(lblMedico);

        cboMedico = new JComboBox<>();

        cboMedico.setBounds(550,80,320,25);

        panelDatos.add(cboMedico);

        // FECHA
        
        lblFecha = new JLabel("Fecha");

        lblFecha.setBounds(30,130,90,25);

        panelDatos.add(lblFecha);

        txtFecha = new JTextField();

        txtFecha.setBounds(120,130,150,25);

        panelDatos.add(txtFecha);

        // HORA
        
        lblHora = new JLabel("Hora");

        lblHora.setBounds(320,130,70,25);

        panelDatos.add(lblHora);

        txtHora = new JTextField();

        txtHora.setBounds(380,130,120,25);

        panelDatos.add(txtHora);

        // ESTADO
        
        lblEstado = new JLabel("Estado");

        lblEstado.setBounds(540,130,70,25);

        panelDatos.add(lblEstado);

        cboEstado = new JComboBox<>();

        cboEstado.addItem("Programada");
        cboEstado.addItem("Atendida");
        cboEstado.addItem("Cancelada");

        cboEstado.setBounds(620,130,180,25);

        panelDatos.add(cboEstado);

        // BOTONES
        
        btnNuevo = new JButton("Nuevo");

        btnNuevo.setBounds(20,260,120,35);

        getContentPane().add(btnNuevo);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(150,260,120,35);

        getContentPane().add(btnGuardar);

        btnActualizar = new JButton("Actualizar");

        btnActualizar.setBounds(280,260,120,35);

        getContentPane().add(btnActualizar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(410,260,120,35);

        getContentPane().add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(540,260,120,35);

        getContentPane().add(btnLimpiar);

        // TABLA
        
        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Paciente");

        modeloTabla.addColumn("Médico");

        modeloTabla.addColumn("Fecha");

        modeloTabla.addColumn("Hora");

        modeloTabla.addColumn("Estado");

        tblCitas = new JTable(modeloTabla);

        tblCitas.setSelectionMode(

                ListSelectionModel.SINGLE_SELECTION);

        tblCitas.setRowHeight(24);

        tblCitas.getTableHeader()

                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblCitas);

        scrollTabla.setBounds(20,320,920,260);

        getContentPane().add(scrollTabla);

    }

    

    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> {

            limpiarCampos();

            cboPaciente.requestFocus();

        });

        btnGuardar.addActionListener(_ -> guardarCita());

        btnBuscar.addActionListener(_ -> buscarCita());

        btnActualizar.addActionListener(_ -> actualizarCita());

        btnEliminar.addActionListener(_ -> eliminarCita());

        btnLimpiar.addActionListener(_ -> limpiarCampos());

        tblCitas.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }

    private void listarCitas() {

        modeloTabla.setRowCount(0);

        List<Cita> lista = dao.listar();

        for (Cita cita : lista) {

        	modeloTabla.addRow(new Object[] {

        		    cita.getIdCita(),

        		    cita.getPaciente(),

        		    cita.getMedico(),

        		    cita.getFecha(),

        		    cita.getHora(),

        		    cita.getEstado()

        		});

        }

    }

    private void cargarPacientes() {

        cboPaciente.removeAllItems();

        List<Paciente> lista = pacienteDAO.listar();

        for (Paciente paciente : lista) {

            cboPaciente.addItem(paciente);

        }

    }

    private void cargarMedicos() {

        cboMedico.removeAllItems();

        List<Medico> lista = medicoDAO.listar();

        for (Medico medico : lista) {

            cboMedico.addItem(medico);

        }

    }

    private void limpiarCampos() {

        txtIdCita.setText("");

        txtFecha.setText("");

        txtHora.setText("");

        if (cboPaciente.getItemCount() > 0) {

            cboPaciente.setSelectedIndex(0);

        }

        if (cboMedico.getItemCount() > 0) {

            cboMedico.setSelectedIndex(0);

        }

        cboEstado.setSelectedIndex(0);

    }

    private boolean validarCampos() {

        if (txtFecha.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese la fecha.");

            txtFecha.requestFocus();

            return false;

        }

        if (txtHora.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese la hora.");

            txtHora.requestFocus();

            return false;

        }

        return true;

    }

    private void guardarCita() {

        if (!validarCampos()) {

            return;

        }

        try {

            Cita cita = new Cita();

            cita.setPaciente(

                    (Paciente) cboPaciente.getSelectedItem());

            cita.setMedico(

                    (Medico) cboMedico.getSelectedItem());

            cita.setFecha(

                    java.time.LocalDate.parse(

                            txtFecha.getText().trim()));

            cita.setHora(

                    java.time.LocalTime.parse(

                            txtHora.getText().trim()));

            cita.setEstado(

                    cboEstado.getSelectedItem().toString());

            boolean registrado = dao.insertar(cita);

            if (registrado) {

                JOptionPane.showMessageDialog(

                        this,

                        "Cita registrada correctamente.");

                listarCitas();

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(

                        this,

                        "No fue posible registrar la cita.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(

                    this,

                    "Formato incorrecto.\n\n"
                  + "Fecha: AAAA-MM-DD\n"
                  + "Hora: HH:MM");

        }

    }

    private void buscarCita() {

        if (txtIdCita.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el ID de la cita.");

            return;

        }

        int id = Integer.parseInt(

                txtIdCita.getText());

        Cita cita = dao.buscar(id);

        if (cita != null) {

            txtFecha.setText(

                    cita.getFecha().toString());

            txtHora.setText(

                    cita.getHora().toString());

            cboEstado.setSelectedItem(

                    cita.getEstado());

            for (int i = 0; i < cboPaciente.getItemCount(); i++) {

                Paciente paciente = cboPaciente.getItemAt(i);

                if (paciente.getIdPaciente() ==
                        cita.getPaciente().getIdPaciente()) {

                    cboPaciente.setSelectedIndex(i);

                    break;

                }

            }

            for (int i = 0; i < cboMedico.getItemCount(); i++) {

                Medico medico = cboMedico.getItemAt(i);

                if (medico.getIdMedico() ==
                        cita.getMedico().getIdMedico()) {

                    cboMedico.setSelectedIndex(i);

                    break;

                }

            }

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No existe una cita con ese ID.");

        }

    }

    private void actualizarCita() {

        if (!validarCampos()) {

            return;

        }

        try {

            Cita cita = new Cita();

            cita.setIdCita(

                    Integer.parseInt(

                            txtIdCita.getText()));

            cita.setPaciente(

                    (Paciente) cboPaciente.getSelectedItem());

            cita.setMedico(

                    (Medico) cboMedico.getSelectedItem());

            cita.setFecha(

                    java.time.LocalDate.parse(

                            txtFecha.getText().trim()));

            cita.setHora(

                    java.time.LocalTime.parse(

                            txtHora.getText().trim()));

            cita.setEstado(

                    cboEstado.getSelectedItem().toString());

            boolean actualizado = dao.actualizar(cita);

            if (actualizado) {

                JOptionPane.showMessageDialog(

                        this,

                        "Cita actualizada correctamente.");

                listarCitas();

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(

                        this,

                        "No fue posible actualizar.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(

                    this,

                    "Formato incorrecto.\n\n"
                  + "Fecha: AAAA-MM-DD\n"
                  + "Hora: HH:MM");

        }

    }

    private void eliminarCita() {

        if (txtIdCita.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione una cita.");

            return;

        }

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea eliminar esta cita?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion != JOptionPane.YES_OPTION) {

            return;

        }

        int id = Integer.parseInt(

                txtIdCita.getText());

        boolean eliminado = dao.eliminar(id);

        if (eliminado) {

            JOptionPane.showMessageDialog(

                    this,

                    "Cita eliminada correctamente.");

            listarCitas();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible eliminar.");

        }

    }

    private void seleccionarFila() {

        int fila = tblCitas.getSelectedRow();

        if (fila == -1) {

            return;

        }

        txtIdCita.setText(

                modeloTabla.getValueAt(fila,0).toString());

        txtFecha.setText(

                modeloTabla.getValueAt(fila,3).toString());

        txtHora.setText(

                modeloTabla.getValueAt(fila,4).toString());

        cboEstado.setSelectedItem(

                modeloTabla.getValueAt(fila,5).toString());

        int idPaciente = Integer.parseInt(

                modeloTabla.getValueAt(fila,1).toString());

        for (int i=0; i<cboPaciente.getItemCount(); i++) {

            Paciente paciente = cboPaciente.getItemAt(i);

            if (paciente.getIdPaciente()==idPaciente) {

                cboPaciente.setSelectedIndex(i);

                break;

            }

        }

        int idMedico = Integer.parseInt(

                modeloTabla.getValueAt(fila,2).toString());

        for (int i=0; i<cboMedico.getItemCount(); i++) {

            Medico medico = cboMedico.getItemAt(i);

            if (medico.getIdMedico()==idMedico) {

                cboMedico.setSelectedIndex(i);

                break;

            }

        }

    }

}