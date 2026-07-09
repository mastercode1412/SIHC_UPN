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

import dao.PagoDAO;

public class FrmReportePagos extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private PagoDAO pagoDAO;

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

    private JTable tblPagos;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

     // CONSTRUCTOR
    //=========================================

    public FrmReportePagos() {

        pagoDAO = new PagoDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarPagos();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Reporte de Pagos");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20,20,980,620);

        getContentPane().setLayout(null);

    }

    // CONTROLES
    //=========================================

    private void inicializarControles() {

        panelBusqueda = new JPanel();

        panelBusqueda.setBorder(
                new TitledBorder("Búsqueda de Pagos"));

        panelBusqueda.setLayout(null);

        panelBusqueda.setBounds(20,20,920,90);

        getContentPane().add(panelBusqueda);

        lblBuscar = new JLabel("Método");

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

        modeloTabla.addColumn("Cita");

        modeloTabla.addColumn("Monto");

        modeloTabla.addColumn("Fecha");

        modeloTabla.addColumn("Método de Pago");

        tblPagos = new JTable(modeloTabla);

        tblPagos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblPagos.setRowHeight(24);

        tblPagos.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblPagos);

        scrollTabla.setBounds(20,130,920,420);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnBuscar.addActionListener(_ -> buscarPago());

        btnLimpiar.addActionListener(_ -> limpiarBusqueda());

    }

    // CARGAR PAGOS
    //=========================================

    private void cargarPagos() {

        modeloTabla.setRowCount(0);

        List<modelo.Pago> lista = pagoDAO.listar();

        for (modelo.Pago pago : lista) {

            modeloTabla.addRow(new Object[] {

                    pago.getIdPago(),

                    pago.getCita(),

                    pago.getMonto(),

                    pago.getFechaPago(),

                    pago.getMetodoPago()

            });

        }

    }

    // BUSCAR PAGO
    //=========================================

    private void buscarPago() {

        String texto = txtBuscar.getText().trim().toLowerCase();

        modeloTabla.setRowCount(0);

        List<modelo.Pago> lista = pagoDAO.listar();

        for (modelo.Pago pago : lista) {

            String metodo =
                    pago.getMetodoPago().toLowerCase();

            if (metodo.contains(texto)) {

                modeloTabla.addRow(new Object[] {

                        pago.getIdPago(),

                        pago.getCita(),

                        pago.getMonto(),

                        pago.getFechaPago(),

                        pago.getMetodoPago()

                });

            }

        }

    }

    // LIMPIAR BÚSQUEDA
    //=========================================

    private void limpiarBusqueda() {

        txtBuscar.setText("");

        txtBuscar.requestFocus();

        cargarPagos();

    }

}