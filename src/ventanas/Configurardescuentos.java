package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Configurardescuentos extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField txtP1, txtP2, txtP3, txtP4;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Configurardescuentos frame = new Configurardescuentos();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Configurardescuentos() {
        setTitle("Configurar porcentajes de descuento");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 410, 220);
        getContentPane().setLayout(null);

        txtP1 = crearFila("1 a 5 unidades", menuprincipal.porcentaje1, 20);
        txtP2 = crearFila("6 a 10 unidades", menuprincipal.porcentaje2, 55);
        txtP3 = crearFila("11 a 15 unidades", menuprincipal.porcentaje3, 90);
        txtP4 = crearFila("Más de 15 unidades", menuprincipal.porcentaje4, 125);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(290, 17, 90, 25);
        btnAceptar.addActionListener(e -> guardarDescuentos());
        getContentPane().add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(290, 52, 90, 25);
        btnCancelar.addActionListener(e -> dispose());
        getContentPane().add(btnCancelar);
    }

    private JTextField crearFila(String texto, double valor, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(20, y, 130, 20);
        getContentPane().add(lbl);

        JTextField txt = new JTextField(String.valueOf(valor));
        txt.setBounds(160, y - 3, 80, 25);
        menuprincipal.restringirSoloDecimales(txt);
        getContentPane().add(txt);

        JLabel lblPorc = new JLabel("%");
        lblPorc.setBounds(248, y, 20, 20);
        getContentPane().add(lblPorc);

        return txt;
    }

    private void guardarDescuentos() {
        if (txtP1.getText().trim().isEmpty() || txtP2.getText().trim().isEmpty() ||
            txtP3.getText().trim().isEmpty() || txtP4.getText().trim().isEmpty()) {
            menuprincipal.mostrarError(this, "Complete todos los porcentajes antes de guardar.");
            return;
        }

        try {
            double p1 = Double.parseDouble(txtP1.getText().trim());
            double p2 = Double.parseDouble(txtP2.getText().trim());
            double p3 = Double.parseDouble(txtP3.getText().trim());
            double p4 = Double.parseDouble(txtP4.getText().trim());

            if (p1 < 0 || p2 < 0 || p3 < 0 || p4 < 0 || p1 > 100 || p2 > 100 || p3 > 100 || p4 > 100) {
                menuprincipal.mostrarError(this, "Los porcentajes deben estar entre 0 y 100.");
                return;
            }

            menuprincipal.porcentaje1 = p1;
            menuprincipal.porcentaje2 = p2;
            menuprincipal.porcentaje3 = p3;
            menuprincipal.porcentaje4 = p4;
            dispose();
        } catch (NumberFormatException ex) {
            menuprincipal.mostrarError(this, "Ingrese porcentajes numéricos válidos.");
        }
    }
}
