package vista;

import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

import dao.EspecialidadDAO;
import dao.MedicoDAO;
import modelo.Especialidad;
import modelo.Medico;

public class FrmMedico extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    
    private MedicoDAO dao = new MedicoDAO();

    private EspecialidadDAO daoEspecialidad = new EspecialidadDAO();

    // PANEL
    
    private JPanel panelDatos;

    // LABELS
    
    private JLabel lblIdMedico;
    private JLabel lblNombres;
    private JLabel lblApellidos;
    private JLabel lblColegiatura;
    private JLabel lblEspecialidad;

    // TEXTFIELD
    
    private JTextField txtIdMedico;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtColegiatura;

    // COMBOBOX
    
    private JComboBox<Especialidad> cboEspecialidad;

    // BOTONES
    
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    // TABLA
    
    private JTable tblMedicos;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    
    public FrmMedico() {

        inicializarFormulario();

        inicializarComponentes();

        registrarEventos();

        cargarEspecialidades();

        listarMedicos();

    }

    
    // INICIALIZAR FORMULARIO
    
    private void inicializarFormulario() {

        setTitle("Mantenimiento de Médicos");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,950,620);

        getContentPane().setLayout(null);

    }

    // COMPONENTES
    
    private void inicializarComponentes() {

        panelDatos = new JPanel();

        panelDatos.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del Médico"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,900,200);

        getContentPane().add(panelDatos);

        //---------------------------------------
        // ID
        //---------------------------------------

        lblIdMedico = new JLabel("ID");

        lblIdMedico.setBounds(30,35,80,25);

        panelDatos.add(lblIdMedico);

        txtIdMedico = new JTextField();
        
        txtIdMedico.setEditable(false);

        txtIdMedico.setBounds(120,35,80,25);

        panelDatos.add(txtIdMedico);

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(220,35,110,25);

        panelDatos.add(btnBuscar);

        //---------------------------------------
        // NOMBRES
        //---------------------------------------

        lblNombres = new JLabel("Nombres");

        lblNombres.setBounds(30,75,80,25);

        panelDatos.add(lblNombres);

        txtNombres = new JTextField();

        txtNombres.setBounds(120,75,300,25);

        panelDatos.add(txtNombres);

        //---------------------------------------
        // APELLIDOS
        //---------------------------------------

        lblApellidos = new JLabel("Apellidos");

        lblApellidos.setBounds(450,75,80,25);

        panelDatos.add(lblApellidos);

        txtApellidos = new JTextField();

        txtApellidos.setBounds(540,75,300,25);

        panelDatos.add(txtApellidos);

        //---------------------------------------
        // COLEGIATURA
        //---------------------------------------

        lblColegiatura = new JLabel("Colegiatura");

        lblColegiatura.setBounds(30,120,80,25);

        panelDatos.add(lblColegiatura);

        txtColegiatura = new JTextField();

        txtColegiatura.setBounds(120,120,180,25);

        panelDatos.add(txtColegiatura);

        //---------------------------------------
        // ESPECIALIDAD
        //---------------------------------------

        lblEspecialidad = new JLabel("Especialidad");

        lblEspecialidad.setBounds(340,120,90,25);

        panelDatos.add(lblEspecialidad);

        cboEspecialidad = new JComboBox<>();

        cboEspecialidad.setBounds(440,120,250,25);

        panelDatos.add(cboEspecialidad);

        //---------------------------------------
        // BOTONES
        //---------------------------------------

        btnNuevo = new JButton("Nuevo");

        btnNuevo.setBounds(20,240,120,35);

        getContentPane().add(btnNuevo);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(150,240,120,35);

        getContentPane().add(btnGuardar);

        btnActualizar = new JButton("Actualizar");

        btnActualizar.setBounds(280,240,120,35);

        getContentPane().add(btnActualizar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(410,240,120,35);

        getContentPane().add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(540,240,120,35);

        getContentPane().add(btnLimpiar);

        //---------------------------------------
        // TABLA
        //---------------------------------------

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Nombres");

        modeloTabla.addColumn("Apellidos");

        modeloTabla.addColumn("Colegiatura");

        modeloTabla.addColumn("Especialidad");

        tblMedicos = new JTable(modeloTabla);

        tblMedicos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblMedicos.setRowHeight(24);

        tblMedicos.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblMedicos);

        scrollTabla.setBounds(20,300,900,250);

        getContentPane().add(scrollTabla);

    }

    

    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> {

            limpiarCampos();

            txtNombres.requestFocus();

        });

        btnGuardar.addActionListener(_ -> guardarMedico());

        btnBuscar.addActionListener(_ -> buscarMedico());

        btnActualizar.addActionListener(_ -> actualizarMedico());

        btnEliminar.addActionListener(_ -> eliminarMedico());

        btnLimpiar.addActionListener(_ -> limpiarCampos());

        tblMedicos.getSelectionModel().addListSelectionListener(event -> {

            if (!event.getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }

    private void listarMedicos() {

        modeloTabla.setRowCount(0);

        List<modelo.Medico> lista = dao.listar();

        for (modelo.Medico medico : lista) {

            modeloTabla.addRow(new Object[] {

                    medico.getIdMedico(),

                    medico.getNombres(),

                    medico.getApellidos(),

                    medico.getColegiatura(),

                    medico.getEspecialidad().getNombreEspecialidad()

            });

        }

    }

    private void cargarEspecialidades() {

        cboEspecialidad.removeAllItems();

        List<Especialidad> lista = daoEspecialidad.listar();

        for (Especialidad especialidad : lista) {

            cboEspecialidad.addItem(especialidad);

        }

    }

    private void limpiarCampos() {

        txtIdMedico.setText("");

        txtNombres.setText("");

        txtApellidos.setText("");

        txtColegiatura.setText("");

        if (cboEspecialidad.getItemCount() > 0) {

            cboEspecialidad.setSelectedIndex(0);

        }

        tblMedicos.clearSelection();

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

        if (txtColegiatura.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese la colegiatura.");

            txtColegiatura.requestFocus();

            return false;

        }

        if (cboEspecialidad.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione una especialidad.");

            return false;

        }

        return true;

    }

    private void guardarMedico() {

        if (!validarCampos()) {

            return;

        }

        Medico medico = new Medico();

        medico.setNombres(
                txtNombres.getText().trim());

        medico.setApellidos(
                txtApellidos.getText().trim());

        medico.setColegiatura(
                txtColegiatura.getText().trim());

        medico.setEspecialidad(

                (Especialidad) cboEspecialidad.getSelectedItem());

        if (dao.insertar(medico)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Médico registrado correctamente.");

            listarMedicos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible registrar el médico.");

        }

    }

    private void buscarMedico() {

        if (txtIdMedico.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el ID del médico.");

            txtIdMedico.requestFocus();

            return;

        }

        Medico medico = dao.buscar(

                Integer.parseInt(
                        txtIdMedico.getText()));

        if (medico == null) {

            JOptionPane.showMessageDialog(

                    this,

                    "Médico no encontrado.");

            return;

        }

        txtNombres.setText(

                medico.getNombres());

        txtApellidos.setText(

                medico.getApellidos());

        txtColegiatura.setText(

                medico.getColegiatura());

        for (int i = 0; i < cboEspecialidad.getItemCount(); i++) {

            Especialidad especialidad =
                    cboEspecialidad.getItemAt(i);

            if (especialidad.getIdEspecialidad() ==

                    medico.getEspecialidad().getIdEspecialidad()) {

                cboEspecialidad.setSelectedIndex(i);

                break;

            }

        }

    }

    private void actualizarMedico() {

        if (txtIdMedico.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un médico.");

            return;

        }

        if (!validarCampos()) {

            return;

        }

        Medico medico = new Medico();

        medico.setIdMedico(

                Integer.parseInt(
                        txtIdMedico.getText()));

        medico.setNombres(
                txtNombres.getText().trim());

        medico.setApellidos(
                txtApellidos.getText().trim());

        medico.setColegiatura(
                txtColegiatura.getText().trim());

        medico.setEspecialidad(

                (Especialidad) cboEspecialidad.getSelectedItem());

        if (dao.actualizar(medico)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Médico actualizado correctamente.");

            listarMedicos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible actualizar el médico.");

        }

    }

    private void eliminarMedico() {

        if (txtIdMedico.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un médico.");

            return;

        }

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea eliminar el médico?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion != JOptionPane.YES_OPTION) {

            return;

        }

        if (dao.eliminar(

                Integer.parseInt(
                        txtIdMedico.getText()))) {

            JOptionPane.showMessageDialog(

                    this,

                    "Médico eliminado correctamente.");

            listarMedicos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No fue posible eliminar el médico.");

        }

    }

    private void seleccionarFila() {

        int fila = tblMedicos.getSelectedRow();

        if (fila == -1) {

            return;

        }

        txtIdMedico.setText(

                modeloTabla.getValueAt(fila,0).toString());

        txtNombres.setText(

                modeloTabla.getValueAt(fila,1).toString());

        txtApellidos.setText(

                modeloTabla.getValueAt(fila,2).toString());

        txtColegiatura.setText(

                modeloTabla.getValueAt(fila,3).toString());

        String nombreEspecialidad =

                modeloTabla.getValueAt(fila,4).toString();

        for (int i = 0; i < cboEspecialidad.getItemCount(); i++) {

            Especialidad especialidad =

                    cboEspecialidad.getItemAt(i);

            if (especialidad.getNombreEspecialidad()

                    .equals(nombreEspecialidad)) {

                cboEspecialidad.setSelectedIndex(i);

                break;

            }

        }

    }

}