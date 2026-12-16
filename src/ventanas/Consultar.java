package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Consultar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> cboModelo;
    private JTextField txtPrecio, txtAlmacenamiento, txtAncho, txtAlto, txtGrosor;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Consultar frame = new Consultar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Consultar() {
        setTitle("Consultar equipo");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 430, 295);
        getContentPane().setLayout(null);

        JLabel lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(20, 25, 115, 20);
        getContentPane().add(lblModelo);

        cboModelo = new JComboBox<>(new String[] {
            menuprincipal.modelo0, menuprincipal.modelo1, menuprincipal.modelo2,
            menuprincipal.modelo3, menuprincipal.modelo4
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
                cargarCampos(menuprincipal.precio0, menuprincipal.almacenamiento0, menuprincipal.ancho0, menuprincipal.alto0, menuprincipal.grosor0);
                break;
            case 1:
                cargarCampos(menuprincipal.precio1, menuprincipal.almacenamiento1, menuprincipal.ancho1, menuprincipal.alto1, menuprincipal.grosor1);
                break;
            case 2:
                cargarCampos(menuprincipal.precio2, menuprincipal.almacenamiento2, menuprincipal.ancho2, menuprincipal.alto2, menuprincipal.grosor2);
                break;
            case 3:
                cargarCampos(menuprincipal.precio3, menuprincipal.almacenamiento3, menuprincipal.ancho3, menuprincipal.alto3, menuprincipal.grosor3);
                break;
            case 4:
                cargarCampos(menuprincipal.precio4, menuprincipal.almacenamiento4, menuprincipal.ancho4, menuprincipal.alto4, menuprincipal.grosor4);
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
