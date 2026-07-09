package vista;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import dao.EspecialidadDAO;
import modelo.Especialidad;

public class FrmEspecialidad extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    // DAO
    
    private EspecialidadDAO dao = new EspecialidadDAO();

    // Panel
    
    private JPanel panelDatos;

    // Labels
    
    private JLabel lblIdEspecialidad;
    private JLabel lblNombre;
    private JLabel lblDescripcion;

    // Cajas de texto
    
    private JTextField txtIdEspecialidad;
    private JTextField txtNombre;
    private JTextField txtDescripcion;

    // Botones
    
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    // Tabla
    
    private JTable tblEspecialidades;
    private JScrollPane scrollTabla;
    private DefaultTableModel modeloTabla;

    // Constructor
    
    public FrmEspecialidad() {

        inicializarFormulario();

        inicializarComponentes();

        registrarEventos();

        listarEspecialidades();

    }

    // Inicializar formulario
    
    private void inicializarFormulario() {

        setTitle("Mantenimiento de Especialidades");

        setClosable(true);

        setIconifiable(true);

        setMaximizable(true);

        setResizable(true);

        setBounds(20, 20, 900, 600);

        getContentPane().setLayout(null);

    }

    // Inicializar componentes
    
    private void inicializarComponentes() {

        // Panel principal

        panelDatos = new JPanel();

        panelDatos.setBorder(BorderFactory.createTitledBorder(
                "Datos de la Especialidad"));

        panelDatos.setLayout(null);

        panelDatos.setBounds(20, 20, 840, 180);

        getContentPane().add(panelDatos);

        // ID

        lblIdEspecialidad = new JLabel("ID");

        lblIdEspecialidad.setBounds(30, 35, 80, 25);

        panelDatos.add(lblIdEspecialidad);

        txtIdEspecialidad = new JTextField();

        txtIdEspecialidad.setBounds(110, 35, 80, 25);
        
        txtIdEspecialidad.setEditable(false);

        panelDatos.add(txtIdEspecialidad);

        // Botón Buscar

        btnBuscar = new JButton("Buscar");

        btnBuscar.setBounds(220, 35, 110, 25);

        panelDatos.add(btnBuscar);

        // Nombre

        lblNombre = new JLabel("Nombre");

        lblNombre.setBounds(30, 80, 80, 25);

        panelDatos.add(lblNombre);

        txtNombre = new JTextField();

        txtNombre.setBounds(110, 80, 250, 25);

        panelDatos.add(txtNombre);

        // Descripción

        lblDescripcion = new JLabel("Descripción");

        lblDescripcion.setBounds(30, 120, 80, 25);

        panelDatos.add(lblDescripcion);

        txtDescripcion = new JTextField();

        txtDescripcion.setBounds(110, 120, 500, 25);

        panelDatos.add(txtDescripcion);

        // Botones
        
        btnNuevo = new JButton("Nuevo");

        btnNuevo.setBounds(20, 220, 120, 35);

        getContentPane().add(btnNuevo);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(150, 220, 120, 35);

        getContentPane().add(btnGuardar);

        btnActualizar = new JButton("Actualizar");

        btnActualizar.setBounds(280, 220, 120, 35);

        getContentPane().add(btnActualizar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(410, 220, 120, 35);

        getContentPane().add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(540, 220, 120, 35);

        getContentPane().add(btnLimpiar);

        // JTable
        
        modeloTabla = new DefaultTableModel(

                null,

                new String[] {

                        "ID",

                        "Nombre Especialidad",

                        "Descripción"

                }) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        tblEspecialidades = new JTable(modeloTabla);

        tblEspecialidades.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblEspecialidades.setRowHeight(24);

        tblEspecialidades.getTableHeader()
                .setReorderingAllowed(false);

        scrollTabla = new JScrollPane(tblEspecialidades);

        scrollTabla.setBounds(20, 280, 840, 240);

        getContentPane().add(scrollTabla);

    }

   
 // Registrar eventos
 
 private void registrarEventos() {

	 btnNuevo.addActionListener(_ -> {

		    limpiarCampos();

		    txtNombre.requestFocus();

		});

     btnGuardar.addActionListener(_ -> guardarEspecialidad());

     btnBuscar.addActionListener(_ -> buscarEspecialidad());

     btnActualizar.addActionListener(_ -> actualizarEspecialidad());

     btnEliminar.addActionListener(_ -> eliminarEspecialidad());

     tblEspecialidades.getSelectionModel().addListSelectionListener(e -> {

         if (!e.getValueIsAdjusting()) {

             seleccionarFila();

         }

     });

 }

//LISTAR ESPECIALIDADES

private void listarEspecialidades() {

  modeloTabla.setRowCount(0);

  for (Especialidad especialidad : dao.listar()) {

      modeloTabla.addRow(new Object[] {

              especialidad.getIdEspecialidad(),

              especialidad.getNombreEspecialidad(),

              especialidad.getDescripcion()

      });

  }

}

//Limpiar formulario

private void limpiarCampos() {

 txtIdEspecialidad.setText("");

 txtIdEspecialidad.setEditable(false);

 txtNombre.setText("");

 txtDescripcion.setText("");

 tblEspecialidades.clearSelection();

 txtNombre.requestFocus();

}

//Validar datos

private boolean validarCampos() {

 if (txtNombre.getText().trim().isEmpty()) {

     JOptionPane.showMessageDialog(

             this,

             "Ingrese el nombre de la especialidad.");

     txtNombre.requestFocus();

     return false;

 }

 if (txtDescripcion.getText().trim().isEmpty()) {

     JOptionPane.showMessageDialog(

             this,

             "Ingrese la descripción.");

     txtDescripcion.requestFocus();

     return false;

 }

 return true;

}

//Guardar especialidad

private void guardarEspecialidad() {

 if (!validarCampos()) {

     return;

 }

 try {

     Especialidad especialidad = new Especialidad();

     especialidad.setNombreEspecialidad(

             txtNombre.getText().trim());

     especialidad.setDescripcion(

             txtDescripcion.getText().trim());

     boolean registrado = dao.insertar(especialidad);

     if (registrado) {

         JOptionPane.showMessageDialog(

                 this,

                 "Especialidad registrada correctamente.");

         listarEspecialidades();

         limpiarCampos();

     } else {

         JOptionPane.showMessageDialog(

                 this,

                 "No fue posible registrar la especialidad.");

     }

 } catch (Exception e) {

     JOptionPane.showMessageDialog(

             this,

             "Error : " + e.getMessage());

 }

}

//Buscar especialidad

private void buscarEspecialidad() {

 try {

     if (txtIdEspecialidad.getText().trim().isEmpty()) {

         JOptionPane.showMessageDialog(

                 this,

                 "Ingrese el ID de la especialidad.");

         txtIdEspecialidad.requestFocus();

         return;

     }

     int id = Integer.parseInt(

             txtIdEspecialidad.getText());

     Especialidad especialidad = dao.buscar(id);

     if (especialidad != null) {

         txtNombre.setText(

        		 especialidad.getNombreEspecialidad());

         txtDescripcion.setText(

                 especialidad.getDescripcion());

     } else {

         JOptionPane.showMessageDialog(

                 this,

                 "Especialidad no encontrada.");

         limpiarCampos();

     }

 } catch (Exception e) {

     JOptionPane.showMessageDialog(

             this,

             "Error : " + e.getMessage());

 }

}

//Actualizar especialidad

private void actualizarEspecialidad() {

 if (!validarCampos()) {

     return;

 }

 try {

     Especialidad especialidad = new Especialidad();

     especialidad.setIdEspecialidad(

             Integer.parseInt(

                     txtIdEspecialidad.getText()));

     especialidad.setNombreEspecialidad(

             txtNombre.getText().trim());

     especialidad.setDescripcion(

             txtDescripcion.getText().trim());

     boolean actualizado = dao.actualizar(especialidad);

     if (actualizado) {

         JOptionPane.showMessageDialog(

                 this,

                 "Especialidad actualizada correctamente.");

         listarEspecialidades();

         limpiarCampos();

     } else {

         JOptionPane.showMessageDialog(

                 this,

                 "No fue posible actualizar la especialidad.");

     }

 } catch (Exception e) {

     JOptionPane.showMessageDialog(

             this,

             "Error : " + e.getMessage());

 }

}

//Eliminar especialidad

private void eliminarEspecialidad() {

 try {

     if (txtIdEspecialidad.getText().trim().isEmpty()) {

         JOptionPane.showMessageDialog(

                 this,

                 "Seleccione una especialidad.");

         return;

     }

     int opcion = JOptionPane.showConfirmDialog(

             this,

             "¿Desea eliminar esta especialidad?",

             "Confirmación",

             JOptionPane.YES_NO_OPTION);

     if (opcion == JOptionPane.YES_OPTION) {

         int id = Integer.parseInt(

                 txtIdEspecialidad.getText());

         boolean eliminado = dao.eliminar(id);

         if (eliminado) {

             JOptionPane.showMessageDialog(

                     this,

                     "Especialidad eliminada correctamente.");

             listarEspecialidades();

             limpiarCampos();

         } else {

             JOptionPane.showMessageDialog(

                     this,

                     "No fue posible eliminar la especialidad.");

         }

     }

 } catch (Exception e) {

     JOptionPane.showMessageDialog(

             this,

             "Error : " + e.getMessage());

 }

}

// Seleccionar fila
 
 private void seleccionarFila() {

     int fila = tblEspecialidades.getSelectedRow();

     if (fila == -1)

         return;

     txtIdEspecialidad.setText(

             modeloTabla.getValueAt(fila,0).toString());

     txtNombre.setText(

             modeloTabla.getValueAt(fila,1).toString());

     txtDescripcion.setText(

             modeloTabla.getValueAt(fila,2).toString());

 }

}