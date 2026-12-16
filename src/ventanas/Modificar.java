package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Modificar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> cboModelo;
    private JTextField txtPrecio, txtAlmacenamiento, txtAncho, txtAlto, txtGrosor;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Modificar frame = new Modificar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Modificar() {
        setTitle("Modificar equipo");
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

        txtPrecio = crearCampoEditable("Precio (S/):", 60, false);
        txtAlmacenamiento = crearCampoEditable("Almacenamiento (GB):", 95, true);
        txtAncho = crearCampoEditable("Ancho (cm):", 130, false);
        txtAlto = crearCampoEditable("Alto (cm):", 165, false);
        txtGrosor = crearCampoEditable("Grosor (cm):", 200, false);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(320, 22, 85, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(320, 57, 85, 25);
        btnGuardar.addActionListener(e -> guardarCambios());
        getContentPane().add(btnGuardar);

        mostrarDatosModelo(0);
    }

    private JTextField crearCampoEditable(String etiqueta, int y, boolean soloEntero) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setBounds(20, y, 115, 20);
        getContentPane().add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(140, y - 3, 165, 25);
        if (soloEntero) {
            menuprincipal.restringirSoloEnteros(txt);
        } else {
            menuprincipal.restringirSoloDecimales(txt);
        }
        getContentPane().add(txt);
        return txt;
    }

    private void mostrarDatosModelo(int indice) {
        switch (indice) {
            case 0: cargarCampos(menuprincipal.precio0, menuprincipal.almacenamiento0, menuprincipal.ancho0, menuprincipal.alto0, menuprincipal.grosor0); break;
            case 1: cargarCampos(menuprincipal.precio1, menuprincipal.almacenamiento1, menuprincipal.ancho1, menuprincipal.alto1, menuprincipal.grosor1); break;
            case 2: cargarCampos(menuprincipal.precio2, menuprincipal.almacenamiento2, menuprincipal.ancho2, menuprincipal.alto2, menuprincipal.grosor2); break;
            case 3: cargarCampos(menuprincipal.precio3, menuprincipal.almacenamiento3, menuprincipal.ancho3, menuprincipal.alto3, menuprincipal.grosor3); break;
            case 4: cargarCampos(menuprincipal.precio4, menuprincipal.almacenamiento4, menuprincipal.ancho4, menuprincipal.alto4, menuprincipal.grosor4); break;
        }
    }

    private void cargarCampos(double precio, int almacenamiento, double ancho, double alto, double grosor) {
        txtPrecio.setText(String.valueOf(precio));
        txtAlmacenamiento.setText(String.valueOf(almacenamiento));
        txtAncho.setText(String.valueOf(ancho));
        txtAlto.setText(String.valueOf(alto));
        txtGrosor.setText(String.valueOf(grosor));
    }

    private void guardarCambios() {
        if (txtPrecio.getText().trim().isEmpty() || txtAlmacenamiento.getText().trim().isEmpty() ||
            txtAncho.getText().trim().isEmpty() || txtAlto.getText().trim().isEmpty() ||
            txtGrosor.getText().trim().isEmpty()) {
            menuprincipal.mostrarError(this, "Complete todos los campos numéricos antes de guardar.");
            return;
        }

        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int almacenamiento = Integer.parseInt(txtAlmacenamiento.getText().trim());
            double ancho = Double.parseDouble(txtAncho.getText().trim());
            double alto = Double.parseDouble(txtAlto.getText().trim());
            double grosor = Double.parseDouble(txtGrosor.getText().trim());

            if (precio <= 0 || almacenamiento <= 0 || ancho <= 0 || alto <= 0 || grosor <= 0) {
                menuprincipal.mostrarError(this, "Todos los valores numéricos deben ser mayores a cero.");
                return;
            }

            actualizarVariablesGlobales(cboModelo.getSelectedIndex(), precio, almacenamiento, ancho, alto, grosor);
            dispose();
        } catch (NumberFormatException ex) {
            menuprincipal.mostrarError(this, "Ingrese solo valores numéricos válidos (sin letras).");
        }
    }

    private void actualizarVariablesGlobales(int indice, double precio, int almacenamiento, double ancho, double alto, double grosor) {
        switch (indice) {
            case 0:
                menuprincipal.precio0 = precio; menuprincipal.almacenamiento0 = almacenamiento;
                menuprincipal.ancho0 = ancho; menuprincipal.alto0 = alto; menuprincipal.grosor0 = grosor;
                break;
            case 1:
                menuprincipal.precio1 = precio; menuprincipal.almacenamiento1 = almacenamiento;
                menuprincipal.ancho1 = ancho; menuprincipal.alto1 = alto; menuprincipal.grosor1 = grosor;
                break;
            case 2:
                menuprincipal.precio2 = precio; menuprincipal.almacenamiento2 = almacenamiento;
                menuprincipal.ancho2 = ancho; menuprincipal.alto2 = alto; menuprincipal.grosor2 = grosor;
                break;
            case 3:
                menuprincipal.precio3 = precio; menuprincipal.almacenamiento3 = almacenamiento;
                menuprincipal.ancho3 = ancho; menuprincipal.alto3 = alto; menuprincipal.grosor3 = grosor;
                break;
            case 4:
                menuprincipal.precio4 = precio; menuprincipal.almacenamiento4 = almacenamiento;
                menuprincipal.ancho4 = ancho; menuprincipal.alto4 = alto; menuprincipal.grosor4 = grosor;
                break;
        }
    }
}
