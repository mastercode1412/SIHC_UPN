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

import dao.CitaDAO;

public class FrmReporteCitas extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private CitaDAO citaDAO;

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

    private JTable tblCitas;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    //=========================================

    public FrmReporteCitas() {

        citaDAO = new CitaDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarCitas();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Reporte de Citas");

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
                new TitledBorder("Búsqueda de Citas"));

        panelBusqueda.setLayout(null);

        panelBusqueda.setBounds(20,20,980,90);

        getContentPane().add(panelBusqueda);

        lblBuscar = new JLabel("Estado");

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

        modeloTabla.addColumn("Fecha");

        modeloTabla.addColumn("Hora");

        modeloTabla.addColumn("Estado");

        modeloTabla.addColumn("Paciente");

        modeloTabla.addColumn("Médico");

        tblCitas = new JTable(modeloTabla);

        tblCitas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblCitas.setRowHeight(24);

        tblCitas.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblCitas);

        scrollTabla.setBounds(20,130,980,420);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnBuscar.addActionListener(_ -> buscarCita());

        btnLimpiar.addActionListener(_ -> limpiarBusqueda());

    }

    // CARGAR CITAS
    //=========================================

    private void cargarCitas() {

        modeloTabla.setRowCount(0);

        List<modelo.Cita> lista = citaDAO.listar();

        for (modelo.Cita cita : lista) {

            modeloTabla.addRow(new Object[] {

                    cita.getIdCita(),

                    cita.getFecha(),

                    cita.getHora(),

                    cita.getEstado(),

                    cita.getPaciente(),

                    cita.getMedico()

            });

        }

    }

    // BUSCAR CITA
    //=========================================

    private void buscarCita() {

        String texto = txtBuscar.getText().trim().toLowerCase();

        modeloTabla.setRowCount(0);

        List<modelo.Cita> lista = citaDAO.listar();

        for (modelo.Cita cita : lista) {

            String estado = cita.getEstado().toLowerCase();

            if (estado.contains(texto)) {

                modeloTabla.addRow(new Object[] {

                        cita.getIdCita(),

                        cita.getFecha(),

                        cita.getHora(),

                        cita.getEstado(),

                        cita.getPaciente(),

                        cita.getMedico()

                });

            }

        }

    }

    // LIMPIAR BÚSQUEDA
    //=========================================

    private void limpiarBusqueda() {

        txtBuscar.setText("");

        txtBuscar.requestFocus();

        cargarCitas();

    }

}