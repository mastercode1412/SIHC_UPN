package vista;

import java.time.LocalDate;
import java.util.List;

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
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import dao.CitaDAO;
import dao.PagoDAO;
import modelo.Cita;
import modelo.Pago;

public class FrmPago extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    //=========================================

    private PagoDAO pagoDAO;

    private CitaDAO citaDAO;

    // PANEL
    //=========================================

    private JPanel panelDatos;

    // LABELS
    //=========================================

    private JLabel lblId;

    private JLabel lblCita;

    private JLabel lblMonto;

    private JLabel lblFecha;

    private JLabel lblMetodoPago;

    // TEXTFIELD
    //=========================================

    private JTextField txtIdPago;

    private JTextField txtMonto;

    private JTextField txtFechaPago;

    // COMBOBOX
    //=========================================

    private JComboBox<Cita> cboCita;

    private JComboBox<String> cboMetodoPago;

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

    private JTable tblPagos;

    private JScrollPane scrollTabla;

    private DefaultTableModel modeloTabla;

    // CONSTRUCTOR
    //=========================================

    public FrmPago() {

        pagoDAO = new PagoDAO();

        citaDAO = new CitaDAO();

        inicializarFormulario();

        inicializarControles();

        crearTabla();

        cargarCitas();

        cargarPagos();

        registrarEventos();

    }

    // FORMULARIO
    //=========================================

    private void inicializarFormulario() {

        setTitle("Mantenimiento de Pagos");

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

        // PANEL

        panelDatos = new JPanel();

        panelDatos.setBorder(
                new TitledBorder("Datos del Pago"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20,20,920,220);

        getContentPane().add(panelDatos);

        // LABELS
        //=========================================

        lblId = new JLabel("ID");

        lblId.setBounds(30,35,80,25);

        panelDatos.add(lblId);



        lblCita = new JLabel("Cita");

        lblCita.setBounds(30,80,80,25);

        panelDatos.add(lblCita);



        lblMonto = new JLabel("Monto");

        lblMonto.setBounds(30,125,80,25);

        panelDatos.add(lblMonto);



        lblFecha = new JLabel("Fecha");

        lblFecha.setBounds(470,35,80,25);

        panelDatos.add(lblFecha);



        lblMetodoPago = new JLabel("Método");

        lblMetodoPago.setBounds(470,80,100,25);

        panelDatos.add(lblMetodoPago);

         // TEXTFIELD
        //=========================================

        txtIdPago = new JTextField();

        txtIdPago.setBounds(120,35,120,28);

        panelDatos.add(txtIdPago);



        txtMonto = new JTextField();

        txtMonto.setBounds(120,125,180,28);

        panelDatos.add(txtMonto);



        txtFechaPago = new JTextField();

        txtFechaPago.setBounds(570,35,180,28);

        txtFechaPago.setText(
                LocalDate.now().toString());

        panelDatos.add(txtFechaPago);

        // COMBO CITA
        //=========================================

        cboCita = new JComboBox<>();

        cboCita.setBounds(120,80,280,28);

        panelDatos.add(cboCita);

        // COMBO MÉTODO
        //=========================================

        cboMetodoPago = new JComboBox<>();

        cboMetodoPago.addItem("Efectivo");

        cboMetodoPago.addItem("Tarjeta");

        cboMetodoPago.addItem("Yape");

        cboMetodoPago.addItem("Plin");

        cboMetodoPago.addItem("Transferencia");

        cboMetodoPago.setBounds(570,80,180,28);

        panelDatos.add(cboMetodoPago);

        // BOTÓN BUSCAR
        //=========================================

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(260,35,120,28);

        panelDatos.add(btnBuscar);

         // BOTONES
        //=========================================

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

    }

    // TABLA
    //=========================================

    private void crearTabla() {

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Cita");

        modeloTabla.addColumn("Monto");

        modeloTabla.addColumn("Fecha");

        modeloTabla.addColumn("Método");

        tblPagos = new JTable(modeloTabla);

        tblPagos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblPagos.setRowHeight(24);

        tblPagos.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblPagos);

        scrollTabla.setBounds(20,320,920,220);

        getContentPane().add(scrollTabla);

    }
    
    // REGISTRAR EVENTOS
    //=========================================

    private void registrarEventos() {

        btnNuevo.addActionListener(_ -> limpiarCampos());

        btnGuardar.addActionListener(_ -> guardarPago());

        btnActualizar.addActionListener(_ -> actualizarPago());

        btnEliminar.addActionListener(_ -> eliminarPago());

        btnBuscar.addActionListener(_ -> buscarPago());

        btnLimpiar.addActionListener(_ -> limpiarCampos());

        tblPagos.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                seleccionarFila();

            }

        });

    }

    // CARGAR CITAS
    //=========================================

    private void cargarCitas() {

        cboCita.removeAllItems();

        List<Cita> lista = citaDAO.listar();

        for (Cita cita : lista) {

            cboCita.addItem(cita);

        }

    }

    // CARGAR PAGOS
    //=========================================

    private void cargarPagos() {

        modeloTabla.setRowCount(0);

        List<Pago> lista = pagoDAO.listar();

        for (Pago pago : lista) {

            modeloTabla.addRow(new Object[] {

                    pago.getIdPago(),

                    pago.getCita(),

                    pago.getMonto(),

                    pago.getFechaPago(),

                    pago.getMetodoPago()

            });

        }

    }

    // LIMPIAR CAMPOS
    //=========================================

    private void limpiarCampos() {

        txtIdPago.setText("");

        txtMonto.setText("");

        txtFechaPago.setText(
                LocalDate.now().toString());

        cboMetodoPago.setSelectedIndex(0);

        if (cboCita.getItemCount() > 0) {

            cboCita.setSelectedIndex(0);

        }

        txtIdPago.requestFocus();

    }

    // VALIDAR CAMPOS
    //=========================================

    private boolean validarCampos() {

        if (txtMonto.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el monto.");

            txtMonto.requestFocus();

            return false;

        }

        try {

            Double.parseDouble(txtMonto.getText());

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(

                    this,

                    "El monto debe ser numérico.");

            txtMonto.requestFocus();

            return false;

        }

        if (txtFechaPago.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese la fecha.");

            txtFechaPago.requestFocus();

            return false;

        }

        return true;

    }

    // SELECCIONAR FILA
    //=========================================

    private void seleccionarFila() {

        int fila = tblPagos.getSelectedRow();

        if (fila == -1) {

            return;

        }

        txtIdPago.setText(

                modeloTabla.getValueAt(fila,0).toString());

        txtMonto.setText(

                modeloTabla.getValueAt(fila,2).toString());

        txtFechaPago.setText(

                modeloTabla.getValueAt(fila,3).toString());

        cboMetodoPago.setSelectedItem(

                modeloTabla.getValueAt(fila,4).toString());

        Cita citaSeleccionada =
                (Cita) modeloTabla.getValueAt(fila,1);

        for (int i = 0; i < cboCita.getItemCount(); i++) {

            Cita cita = cboCita.getItemAt(i);

            if (cita.getIdCita()
                    == citaSeleccionada.getIdCita()) {

                cboCita.setSelectedIndex(i);

                break;

            }

        }

    }
    
    // GUARDAR PAGO
    //=========================================

    private void guardarPago() {

        if (!validarCampos()) {

            return;

        }

        Pago pago = new Pago();

        pago.setCita(
                (Cita) cboCita.getSelectedItem());

        pago.setMonto(
                Double.parseDouble(txtMonto.getText()));

        pago.setFechaPago(
                LocalDate.parse(txtFechaPago.getText()));

        pago.setMetodoPago(
                cboMetodoPago.getSelectedItem().toString());

        if (pagoDAO.insertar(pago)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Pago registrado correctamente.");

            cargarPagos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo registrar el pago.");

        }

    }

    // BUSCAR PAGO
    //=========================================

    private void buscarPago() {

        if (txtIdPago.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Ingrese el ID del pago.");

            return;

        }

        int id = Integer.parseInt(

                txtIdPago.getText());

        Pago pago = pagoDAO.buscar(id);

        if (pago == null) {

            JOptionPane.showMessageDialog(

                    this,

                    "Pago no encontrado.");

            return;

        }

        txtMonto.setText(

                String.valueOf(pago.getMonto()));

        txtFechaPago.setText(

                pago.getFechaPago().toString());

        cboMetodoPago.setSelectedItem(

                pago.getMetodoPago());

        for (int i = 0; i < cboCita.getItemCount(); i++) {

            Cita cita = cboCita.getItemAt(i);

            if (cita.getIdCita()
                    == pago.getCita().getIdCita()) {

                cboCita.setSelectedIndex(i);

                break;

            }

        }

    }

    // ACTUALIZAR PAGO
    //=========================================

    private void actualizarPago() {

        if (!validarCampos()) {

            return;

        }

        if (txtIdPago.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un pago.");

            return;

        }

        Pago pago = new Pago();

        pago.setIdPago(

                Integer.parseInt(
                        txtIdPago.getText()));

        pago.setCita(

                (Cita) cboCita.getSelectedItem());

        pago.setMonto(

                Double.parseDouble(
                        txtMonto.getText()));

        pago.setFechaPago(

                LocalDate.parse(
                        txtFechaPago.getText()));

        pago.setMetodoPago(

                cboMetodoPago.getSelectedItem().toString());

        if (pagoDAO.actualizar(pago)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Pago actualizado correctamente.");

            cargarPagos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo actualizar el pago.");

        }

    }

    // ELIMINAR PAGO
    //=========================================

    private void eliminarPago() {

        if (txtIdPago.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Seleccione un pago.");

            return;

        }

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea eliminar el pago?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion != JOptionPane.YES_OPTION) {

            return;

        }

        int id = Integer.parseInt(

                txtIdPago.getText());

        if (pagoDAO.eliminar(id)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Pago eliminado correctamente.");

            cargarPagos();

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(

                    this,

                    "No se pudo eliminar el pago.");

        }

    }

}