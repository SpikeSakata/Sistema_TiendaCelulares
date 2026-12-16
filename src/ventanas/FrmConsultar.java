package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.FrmPrincipal;

public class FrmConsultar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> cboModelo;
    private JTextField txtPrecio, txtAlmacenamiento, txtAncho, txtAlto, txtGrosor;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmConsultar frame = new FrmConsultar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmConsultar() {
        setTitle("Consultar equipo");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 430, 295);
        getContentPane().setLayout(null);

        JLabel lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(20, 25, 115, 20);
        getContentPane().add(lblModelo);

        cboModelo = new JComboBox<>(new String[] {
            FrmPrincipal.modelo0, FrmPrincipal.modelo1, FrmPrincipal.modelo2,
            FrmPrincipal.modelo3, FrmPrincipal.modelo4
        });
        cboModelo.setBounds(140, 22, 165, 25);
        cboModelo.addActionListener(e -> mostrarDatosModelo(cboModelo.getSelectedIndex()));
        getContentPane().add(cboModelo);

        txtPrecio = crearCampoNoEditable("Precio (S/):", 60);
        txtAlmacenamiento = crearCampoNoEditable("Almacenamiento (GB):", 95);
        txtAncho = crearCampoNoEditable("Ancho (cm):", 130);
        txtAlto = crearCampoNoEditable("Alto (cm):", 165);
        txtGrosor = crearCampoNoEditable("Grosor (cm):", 200);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(320, 22, 85, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);

        mostrarDatosModelo(0);
    }

    private JTextField crearCampoNoEditable(String etiqueta, int y) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setBounds(20, y, 115, 20);
        getContentPane().add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(140, y - 3, 165, 25);
        txt.setEditable(false);
        getContentPane().add(txt);
        return txt;
    }

    private void mostrarDatosModelo(int indice) {
        switch (indice) {
            case 0:
                cargarCampos(FrmPrincipal.precio0, FrmPrincipal.almacenamiento0, FrmPrincipal.ancho0, FrmPrincipal.alto0, FrmPrincipal.grosor0);
                break;
            case 1:
                cargarCampos(FrmPrincipal.precio1, FrmPrincipal.almacenamiento1, FrmPrincipal.ancho1, FrmPrincipal.alto1, FrmPrincipal.grosor1);
                break;
            case 2:
                cargarCampos(FrmPrincipal.precio2, FrmPrincipal.almacenamiento2, FrmPrincipal.ancho2, FrmPrincipal.alto2, FrmPrincipal.grosor2);
                break;
            case 3:
                cargarCampos(FrmPrincipal.precio3, FrmPrincipal.almacenamiento3, FrmPrincipal.ancho3, FrmPrincipal.alto3, FrmPrincipal.grosor3);
                break;
            case 4:
                cargarCampos(FrmPrincipal.precio4, FrmPrincipal.almacenamiento4, FrmPrincipal.ancho4, FrmPrincipal.alto4, FrmPrincipal.grosor4);
                break;
        }
    }

    private void cargarCampos(double precio, int almacenamiento, double ancho, double alto, double grosor) {
        txtPrecio.setText(String.valueOf(precio));
        txtAlmacenamiento.setText(String.valueOf(almacenamiento));
        txtAncho.setText(String.valueOf(ancho));
        txtAlto.setText(String.valueOf(alto));
        txtGrosor.setText(String.valueOf(grosor));
    }
}
