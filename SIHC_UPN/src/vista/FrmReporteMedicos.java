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

import dao.MedicoDAO;

public class FrmReporteMedicos extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private MedicoDAO medicoDAO;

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

    private JTable tblMedicos;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    //=========================================

    public FrmReporteMedicos() {

        medicoDAO = new MedicoDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarMedicos();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Reporte de Médicos");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,1000,620);

        getContentPane().setLayout(null);

    }

    // CONTROLES
    //=========================================

    private void inicializarControles() {

        panelBusqueda = new JPanel();

        panelBusqueda.setBorder(
                new TitledBorder("Búsqueda de Médicos"));

        panelBusqueda.setLayout(null);

        panelBusqueda.setBounds(20,20,940,90);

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

        modeloTabla.addColumn("Colegiatura");

        modeloTabla.addColumn("Especialidad");

        tblMedicos = new JTable(modeloTabla);

        tblMedicos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblMedicos.setRowHeight(24);

        tblMedicos.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblMedicos);

        scrollTabla.setBounds(20,130,940,420);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnBuscar.addActionListener(_ -> buscarMedico());

        btnLimpiar.addActionListener(_ -> limpiarBusqueda());

    }

    // CARGAR MÉDICOS
    //=========================================

    private void cargarMedicos() {

        modeloTabla.setRowCount(0);

        List<modelo.Medico> lista = medicoDAO.listar();

        for (modelo.Medico medico : lista) {

            modeloTabla.addRow(new Object[] {

                    medico.getIdMedico(),

                    medico.getNombres(),

                    medico.getApellidos(),

                    medico.getColegiatura(),

                    medico.getEspecialidad().getIdEspecialidad()

            });

        }

    }

    // BUSCAR MÉDICO
    //=========================================

    private void buscarMedico() {

        String texto = txtBuscar.getText().trim().toLowerCase();

        modeloTabla.setRowCount(0);

        List<modelo.Medico> lista = medicoDAO.listar();

        for (modelo.Medico medico : lista) {

            String nombres =
                    medico.getNombres().toLowerCase();

            String apellidos =
                    medico.getApellidos().toLowerCase();

            if (nombres.contains(texto)
                    || apellidos.contains(texto)) {

                modeloTabla.addRow(new Object[] {

                        medico.getIdMedico(),

                        medico.getNombres(),

                        medico.getApellidos(),

                        medico.getColegiatura(),

                        medico.getEspecialidad().getIdEspecialidad()

                });

            }

        }

    }

    // LIMPIAR BÚSQUEDA
    
    private void limpiarBusqueda() {

        txtBuscar.setText("");

        txtBuscar.requestFocus();

        cargarMedicos();

    }

}