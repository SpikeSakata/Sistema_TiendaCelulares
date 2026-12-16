package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.FrmPrincipal;

public class FrmModificar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> cboModelo;
    private JTextField txtPrecio, txtAlmacenamiento, txtAncho, txtAlto, txtGrosor;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmModificar frame = new FrmModificar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmModificar() {
        setTitle("Modificar equipo");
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
            FrmPrincipal.restringirSoloEnteros(txt);
        } else {
            FrmPrincipal.restringirSoloDecimales(txt);
        }
        getContentPane().add(txt);
        return txt;
    }

    private void mostrarDatosModelo(int indice) {
        switch (indice) {
            case 0: cargarCampos(FrmPrincipal.precio0, FrmPrincipal.almacenamiento0, FrmPrincipal.ancho0, FrmPrincipal.alto0, FrmPrincipal.grosor0); break;
            case 1: cargarCampos(FrmPrincipal.precio1, FrmPrincipal.almacenamiento1, FrmPrincipal.ancho1, FrmPrincipal.alto1, FrmPrincipal.grosor1); break;
            case 2: cargarCampos(FrmPrincipal.precio2, FrmPrincipal.almacenamiento2, FrmPrincipal.ancho2, FrmPrincipal.alto2, FrmPrincipal.grosor2); break;
            case 3: cargarCampos(FrmPrincipal.precio3, FrmPrincipal.almacenamiento3, FrmPrincipal.ancho3, FrmPrincipal.alto3, FrmPrincipal.grosor3); break;
            case 4: cargarCampos(FrmPrincipal.precio4, FrmPrincipal.almacenamiento4, FrmPrincipal.ancho4, FrmPrincipal.alto4, FrmPrincipal.grosor4); break;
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
            FrmPrincipal.mostrarError(this, "Complete todos los campos numéricos antes de guardar.");
            return;
        }

        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int almacenamiento = Integer.parseInt(txtAlmacenamiento.getText().trim());
            double ancho = Double.parseDouble(txtAncho.getText().trim());
            double alto = Double.parseDouble(txtAlto.getText().trim());
            double grosor = Double.parseDouble(txtGrosor.getText().trim());

            if (precio <= 0 || almacenamiento <= 0 || ancho <= 0 || alto <= 0 || grosor <= 0) {
                FrmPrincipal.mostrarError(this, "Todos los valores numéricos deben ser mayores a cero.");
                return;
            }

            actualizarVariablesGlobales(cboModelo.getSelectedIndex(), precio, almacenamiento, ancho, alto, grosor);
            dispose();
        } catch (NumberFormatException ex) {
            FrmPrincipal.mostrarError(this, "Ingrese solo valores numéricos válidos (sin letras).");
        }
    }

    private void actualizarVariablesGlobales(int indice, double precio, int almacenamiento, double ancho, double alto, double grosor) {
        switch (indice) {
            case 0:
                FrmPrincipal.precio0 = precio; FrmPrincipal.almacenamiento0 = almacenamiento;
                FrmPrincipal.ancho0 = ancho; FrmPrincipal.alto0 = alto; FrmPrincipal.grosor0 = grosor;
                break;
            case 1:
                FrmPrincipal.precio1 = precio; FrmPrincipal.almacenamiento1 = almacenamiento;
                FrmPrincipal.ancho1 = ancho; FrmPrincipal.alto1 = alto; FrmPrincipal.grosor1 = grosor;
                break;
            case 2:
                FrmPrincipal.precio2 = precio; FrmPrincipal.almacenamiento2 = almacenamiento;
                FrmPrincipal.ancho2 = ancho; FrmPrincipal.alto2 = alto; FrmPrincipal.grosor2 = grosor;
                break;
            case 3:
                FrmPrincipal.precio3 = precio; FrmPrincipal.almacenamiento3 = almacenamiento;
                FrmPrincipal.ancho3 = ancho; FrmPrincipal.alto3 = alto; FrmPrincipal.grosor3 = grosor;
                break;
            case 4:
                FrmPrincipal.precio4 = precio; FrmPrincipal.almacenamiento4 = almacenamiento;
                FrmPrincipal.ancho4 = ancho; FrmPrincipal.alto4 = alto; FrmPrincipal.grosor4 = grosor;
                break;
        }
    }
}
