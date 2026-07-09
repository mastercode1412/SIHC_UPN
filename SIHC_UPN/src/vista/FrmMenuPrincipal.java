package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JDesktopPane;
import javax.swing.SwingConstants;


public class FrmMenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    // Barra de menú

    private JMenuBar barraMenu;

    // Menús

    private JMenu menuArchivo;
    private JMenu menuMantenimiento;
    private JMenu menuProcesos;
    private JMenu menuReportes;
    private JMenu menuAyuda;

    // Opciones Archivo

    private JMenuItem itemCerrarSesion;
    private JMenuItem itemSalir;

    // Opciones Mantenimiento

    private JMenuItem itemPacientes;
    private JMenuItem itemEspecialidades;
    private JMenuItem itemMedicos;
    private JMenuItem itemUsuarios;

    // Opciones Procesos

    private JMenuItem itemCitas;
    private JMenuItem itemHistorial;
    private JMenuItem itemPagos;

    // Opciones Reportes

    private JMenuItem itemRepPacientes;
    private JMenuItem itemRepMedicos;
    private JMenuItem itemRepCitas;
    private JMenuItem itemRepPagos;

    // Opciones Ayuda

    private JMenuItem itemAcercaDe;

    // Área de trabajo

    private JDesktopPane escritorio;

    // Etiqueta principal

    private JLabel lblTitulo;

    public FrmMenuPrincipal() {

        inicializarFormulario();

        crearMenu();

        crearEscritorio();
        
        registrarEventos();

    }

    private void inicializarFormulario() {

        setTitle("Sistema de Gestión Clínica");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

    }

    private void crearMenu() {

        barraMenu = new JMenuBar();

        setJMenuBar(barraMenu);

        menuArchivo = new JMenu("Archivo");

        menuMantenimiento = new JMenu("Mantenimiento");

        menuProcesos = new JMenu("Procesos");

        menuReportes = new JMenu("Reportes");

        menuAyuda = new JMenu("Ayuda");

        barraMenu.add(menuArchivo);

        barraMenu.add(menuMantenimiento);

        barraMenu.add(menuProcesos);

        barraMenu.add(menuReportes);

        barraMenu.add(menuAyuda);

        // ARCHIVO

        itemCerrarSesion = new JMenuItem("Cerrar Sesión");

        itemSalir = new JMenuItem("Salir");

        menuArchivo.add(itemCerrarSesion);

        menuArchivo.addSeparator();

        menuArchivo.add(itemSalir);

        // MANTENIMIENTO

        itemPacientes = new JMenuItem("Pacientes");

        itemEspecialidades = new JMenuItem("Especialidades");

        itemMedicos = new JMenuItem("Médicos");

        itemUsuarios = new JMenuItem("Usuarios");

        menuMantenimiento.add(itemPacientes);

        menuMantenimiento.add(itemEspecialidades);

        menuMantenimiento.add(itemMedicos);

        menuMantenimiento.add(itemUsuarios);

        // PROCESOS

        itemCitas = new JMenuItem("Citas");

        itemHistorial = new JMenuItem("Historial Clínico");

        itemPagos = new JMenuItem("Pagos");

        menuProcesos.add(itemCitas);

        menuProcesos.add(itemHistorial);

        menuProcesos.add(itemPagos);

        // REPORTES

        itemRepPacientes = new JMenuItem("Reporte de Pacientes");

        itemRepMedicos = new JMenuItem("Reporte de Médicos");

        itemRepCitas = new JMenuItem("Reporte de Citas");

        itemRepPagos = new JMenuItem("Reporte de Pagos");

        menuReportes.add(itemRepPacientes);

        menuReportes.add(itemRepMedicos);

        menuReportes.add(itemRepCitas);

        menuReportes.add(itemRepPagos);

        // AYUDA

        itemAcercaDe = new JMenuItem("Acerca de...");

        menuAyuda.add(itemAcercaDe);

    }

    private void crearEscritorio() {

        escritorio = new JDesktopPane();

        escritorio.setBackground(new Color(240,240,240));

        setContentPane(escritorio);

        lblTitulo = new JLabel("SISTEMA DE GESTIÓN CLÍNICA");

        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Segoe UI",Font.BOLD,34));

        lblTitulo.setBounds(350,80,700,50);

        escritorio.setLayout(null);

        escritorio.add(lblTitulo);

    }
    
    private void registrarEventos() {

        // Archivo

        itemCerrarSesion.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                cerrarSesion();

            }

        });

        itemSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                salirSistema();

            }

        });

        // Ayuda

        itemAcercaDe.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                acercaDe();

            }

        });

      
     // MANTENIMIENTO
     
     itemPacientes.addActionListener(_ -> abrirFrmPaciente());

     itemEspecialidades.addActionListener(_ -> abrirFrmEspecialidad());

     itemMedicos.addActionListener(_ -> abrirFrmMedico());

     itemUsuarios.addActionListener(_ -> abrirFrmUsuario());

     
     // PROCESOS
     
     itemCitas.addActionListener(_ -> abrirFrmCita());

     itemHistorial.addActionListener(_ -> abrirFrmHistorial());

     itemPagos.addActionListener(_ -> abrirFrmPago());

     
     // REPORTES
    
     itemRepPacientes.addActionListener(_ -> abrirReportePacientes());

     itemRepMedicos.addActionListener(_ -> abrirReporteMedicos());

     itemRepCitas.addActionListener(_ -> abrirReporteCitas());

     itemRepPagos.addActionListener(_ -> abrirReportePagos());
     
    }
    
    private void salirSistema() {

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea salir del sistema?",

                "Confirmación",

                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            System.exit(0);

        }

    }
    
    private void cerrarSesion() {

        int opcion = JOptionPane.showConfirmDialog(

                this,

                "¿Desea cerrar la sesión?",

                "Cerrar Sesión",

                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            FrmLogin login = new FrmLogin();

            login.setVisible(true);

            dispose();

        }

    }
    
    private void acercaDe() {

        JOptionPane.showMessageDialog(

                this,

                "Sistema de Gestión Clínica\n"
              + "Versión 1.0\n\n"
              + "Proyecto Final\n"
              + "Programación Orientada a Objetos",

                "Acerca del Sistema",

                JOptionPane.INFORMATION_MESSAGE);

    }
    
    private void abrirFrmPaciente() {

        FrmPaciente frm = new FrmPaciente();

        escritorio.add(frm);

        frm.setVisible(true);

    }
    
  
 // ABRIR FORMULARIO ESPECIALIDAD
 
 private void abrirFrmEspecialidad() {

     FrmEspecialidad frm = new FrmEspecialidad();

     escritorio.add(frm);

     frm.setVisible(true);

 }

  // ABRIR FORMULARIO MÉDICO
 
 private void abrirFrmMedico() {

	    FrmMedico frm = new FrmMedico();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // ABRIR FORMULARIO USUARIO
 
 private void abrirFrmUsuario() {

	    FrmUsuario frm = new FrmUsuario();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // ABRIR FORMULARIO CITA
 

 private void abrirFrmCita() {

	    FrmCita frm = new FrmCita();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // ABRIR FORMULARIO HISTORIAL CLÍNICO
 
 private void abrirFrmHistorial() {

	    FrmHistorialClinico frm = new FrmHistorialClinico();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // ABRIR FORMULARIO PAGOS
 
 private void abrirFrmPago() {

	    FrmPago frm = new FrmPago();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // REPORTE PACIENTES
 
 private void abrirReportePacientes() {

	    FrmReportePacientes frm = new FrmReportePacientes();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

 
 // REPORTE MÉDICOS
 
 private void abrirReporteMedicos() {

	    FrmReporteMedicos frm = new FrmReporteMedicos();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

  // REPORTE CITAS
 
 private void abrirReporteCitas() {

	    FrmReporteCitas frm = new FrmReporteCitas();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

 private void abrirReportePagos() {

	    FrmReportePagos frm = new FrmReportePagos();

	    escritorio.add(frm);

	    frm.setVisible(true);

	}

}