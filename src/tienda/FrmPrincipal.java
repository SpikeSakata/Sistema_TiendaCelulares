package tienda;

import java.awt.EventQueue;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import ventanas.*;

public class FrmPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    
    public static String modelo0 = "Samsung Galaxy S24";
    public static double precio0 = 3499.0;
    public static int almacenamiento0 = 256;
    public static double ancho0 = 7.06;
    public static double alto0 = 14.70;
    public static double grosor0 = 0.76;

    public static String modelo1 = "iPhone 15";
    public static double precio1 = 3899.0;
    public static int almacenamiento1 = 128;
    public static double ancho1 = 7.16;
    public static double alto1 = 14.76;
    public static double grosor1 = 0.78;

    public static String modelo2 = "Xiaomi Redmi Note 13 Pro";
    public static double precio2 = 1299.0;
    public static int almacenamiento2 = 256;
    public static double ancho2 = 7.42;
    public static double alto2 = 16.12;
    public static double grosor2 = 0.80;

    public static String modelo3 = "Motorola Edge 40 Neo";
    public static double precio3 = 1499.0;
    public static int almacenamiento3 = 256;
    public static double ancho3 = 7.19;
    public static double alto3 = 15.96;
    public static double grosor3 = 0.78;

    public static String modelo4 = "Honor Magic 6 Lite";
    public static double precio4 = 1399.0;
    public static int almacenamiento4 = 256;
    public static double ancho4 = 7.55;
    public static double alto4 = 16.36;
    public static double grosor4 = 0.80;

    public static double porcentaje1 = 7.5;
    public static double porcentaje2 = 10.0;
    public static double porcentaje3 = 12.5;
    public static double porcentaje4 = 15.0;

    public static String obsequio1 = "Mica de hidrogel";
    public static String obsequio2 = "Funda protectora";
    public static String obsequio3 = "Audífonos inalámbricos";

    // --- VARIABLES DE CONTROL DE VENTAS Y CUOTA DIARIA ---
    public static int contadorVentas = 0;
    public static double importeTotalGeneral = 0.0;
    public static double cuotaDiaria = 50000.0;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmPrincipal frame = new FrmPrincipal();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmPrincipal() {
        setTitle("Tienda 1.0 - Venta de Celulares");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 420);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu mnArchivo = new JMenu("Archivo");
        menuBar.add(mnArchivo);

        JMenuItem mntmSalir = new JMenuItem("Salir");
        mntmSalir.addActionListener(e -> System.exit(0));
        mnArchivo.add(mntmSalir);

    
        JMenu mnEquipos = new JMenu("Equipos");
        menuBar.add(mnEquipos);

        JMenuItem mntmConsultar = new JMenuItem("Consultar equipo");
        mntmConsultar.addActionListener(e -> mostrarVentana(new FrmConsultar()));
        mnEquipos.add(mntmConsultar);

        JMenuItem mntmModificar = new JMenuItem("Modificar equipo");
        mntmModificar.addActionListener(e -> mostrarVentana(new FrmModificar()));
        mnEquipos.add(mntmModificar);

        JMenuItem mntmListar = new JMenuItem("Listar equipos");
        mntmListar.addActionListener(e -> mostrarVentana(new FrmListar()));
        mnEquipos.add(mntmListar);

        
        JMenu mnVentas = new JMenu("Ventas");
        menuBar.add(mnVentas);

        JMenuItem mntmVender = new JMenuItem("Vender");
        mntmVender.addActionListener(e -> mostrarVentana(new FrmVender()));
        mnVentas.add(mntmVender);

        JMenu mnConfiguracion = new JMenu("Configuración");
        menuBar.add(mnConfiguracion);

        JMenuItem mntmDescuentos = new JMenuItem("Configurar descuentos");
        mntmDescuentos.addActionListener(e -> mostrarVentana(new FrmConfigurarDescuentos()));
        mnConfiguracion.add(mntmDescuentos);

        JMenuItem mntmObsequios = new JMenuItem("Configurar obsequios");
        mntmObsequios.addActionListener(e -> mostrarVentana(new FrmConfigurarObsequios()));
        mnConfiguracion.add(mntmObsequios);

        // Menú Ayuda
        JMenu mnAyuda = new JMenu("Ayuda");
        menuBar.add(mnAyuda);

        JMenuItem mntmAcerca = new JMenuItem("Acerca de Tienda");
        mntmAcerca.addActionListener(e -> mostrarVentana(new FrmAcercaDe()));
        mnAyuda.add(mntmAcerca);
    }

    private void mostrarVentana(JFrame ventana) {
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }

    public static void mostrarError(java.awt.Component padre, String mensaje) {
        JOptionPane.showMessageDialog(padre, mensaje, "Error de validación", JOptionPane.ERROR_MESSAGE);
    }

   
    public static void restringirSoloEnteros(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
    }

    public static void restringirSoloDecimales(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (Character.isDigit(c)) {
                    return;
                }
                if (c == '.' && !campo.getText().contains(".")) {
                    return;
                }
                e.consume();
            }
        });
    }
}
