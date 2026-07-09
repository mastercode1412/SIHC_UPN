package vista;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import dao.PacienteDAO;

public class FrmReportePacientes extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private PacienteDAO pacienteDAO;

    // PANEL
    //=========================================

    private JPanel panelBusqueda;

     // LABELS
    //=========================================

    private JLabel lblBuscar;

    // TEXTFIELD
    //=========================================

    private JTextField txtBuscar;

    // BOTONES
    //=========================================

    private JButton btnBuscar;

    private JButton btnLimpiar;

    // TABLA
    //=========================================

    private JTable tblPacientes;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    //=========================================

    public FrmReportePacientes() {

        pacienteDAO = new PacienteDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarPacientes();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Reporte de Pacientes");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,1050,620);

        getContentPane().setLayout(null);

    }

    // CONTROLES
    //=========================================

    private void inicializarControles() {

        panelBusqueda = new JPanel();

        panelBusqueda.setBorder(
                new TitledBorder("Búsqueda de Pacientes"));

        panelBusqueda.setLayout(null);

        panelBusqueda.setBounds(20,20,980,90);

        getContentPane().add(panelBusqueda);

        lblBuscar = new JLabel("Nombre");

        lblBuscar.setBounds(30,35,70,25);

        panelBusqueda.add(lblBuscar);

        txtBuscar = new JTextField();

        txtBuscar.setBounds(100,35,300,28);

        panelBusqueda.add(txtBuscar);

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(430,35,120,28);

        panelBusqueda.add(btnBuscar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(570,35,120,28);

        panelBusqueda.add(btnLimpiar);

    }

    // TABLA
    //=========================================

    private void crearTabla() {

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Nombres");

        modeloTabla.addColumn("Apellidos");

        modeloTabla.addColumn("DNI");

        modeloTabla.addColumn("Teléfono");

        modeloTabla.addColumn("Dirección");

        modeloTabla.addColumn("Nacimiento");

        modeloTabla.addColumn("Género");

        tblPacientes = new JTable(modeloTabla);

        tblPacientes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblPacientes.setRowHeight(24);

        tblPacientes.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblPacientes);

        scrollTabla.setBounds(20,130,980,420);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnBuscar.addActionListener(_ -> buscarPaciente());

        btnLimpiar.addActionListener(_ -> limpiarBusqueda());

    }

    // CARGAR PACIENTES
    //=========================================

    private void cargarPacientes() {

        modeloTabla.setRowCount(0);

        List<modelo.Paciente> lista = pacienteDAO.listar();

        for (modelo.Paciente paciente : lista) {

            modeloTabla.addRow(new Object[] {

                    paciente.getIdPaciente(),

                    paciente.getNombres(),

                    paciente.getApellidos(),

                    paciente.getDni(),

                    paciente.getTelefono(),

                    paciente.getDireccion(),

                    paciente.getFechaNacimiento(),

                    paciente.getGenero()

            });

        }

    }

    // BUSCAR PACIENTE
    //=========================================

    private void buscarPaciente() {

        String texto = txtBuscar.getText().trim().toLowerCase();

        modeloTabla.setRowCount(0);

        List<modelo.Paciente> lista = pacienteDAO.listar();

        for (modelo.Paciente paciente : lista) {

            String nombres =
                    paciente.getNombres().toLowerCase();

            String apellidos =
                    paciente.getApellidos().toLowerCase();

            if (nombres.contains(texto)
                    || apellidos.contains(texto)) {

                modeloTabla.addRow(new Object[] {

                        paciente.getIdPaciente(),

                        paciente.getNombres(),

                        paciente.getApellidos(),

                        paciente.getDni(),

                        paciente.getTelefono(),

                        paciente.getDireccion(),

                        paciente.getFechaNacimiento(),

                        paciente.getGenero()

                });

            }

        }

    }

    // LIMPIAR BÚSQUEDA
    //=========================================

    private void limpiarBusqueda() {

        txtBuscar.setText("");

        txtBuscar.requestFocus();

        cargarPacientes();

    }

}