package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Configurarobsequios extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField txtObs1, txtObs2, txtObs3;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Configurarobsequios frame = new Configurarobsequios();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Configurarobsequios() {
        setTitle("Configurar obsequios");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 420, 190);
        getContentPane().setLayout(null);

        txtObs1 = crearFila("1 unidad", menuprincipal.obsequio1, 20);
        txtObs2 = crearFila("2 a 5 unidades", menuprincipal.obsequio2, 55);
        txtObs3 = crearFila("6 a más unidades", menuprincipal.obsequio3, 90);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(300, 17, 90, 25);
        btnAceptar.addActionListener(e -> guardarObsequios());
        getContentPane().add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(300, 52, 90, 25);
        btnCancelar.addActionListener(e -> dispose());
        getContentPane().add(btnCancelar);
    }

    private JTextField crearFila(String texto, String valor, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(20, y, 120, 20);
        getContentPane().add(lbl);

        JTextField txt = new JTextField(valor);
        txt.setBounds(145, y - 3, 135, 25);
        getContentPane().add(txt);
        return txt;
    }

    private void guardarObsequios() {
        String o1 = txtObs1.getText().trim();
        String o2 = txtObs2.getText().trim();
        String o3 = txtObs3.getText().trim();

        if (o1.isEmpty() || o2.isEmpty() || o3.isEmpty()) {
            menuprincipal.mostrarError(this, "Ningún obsequio puede quedar vacío.");
            return;
        }

        menuprincipal.obsequio1 = o1;
        menuprincipal.obsequio2 = o2;
        menuprincipal.obsequio3 = o3;
        dispose();
    }
}
