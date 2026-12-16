package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Listar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextArea txtReporte;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Listar frame = new Listar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Listar() {
        setTitle("Listado de equipos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 460, 380);
        getContentPane().setLayout(null);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(15, 15, 415, 275);
        getContentPane().add(scrollPane);

        txtReporte = new JTextArea();
        txtReporte.setEditable(false);
        scrollPane.setViewportView(txtReporte);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(125, 305, 95, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(235, 305, 95, 25);
        btnListar.addActionListener(e -> listarEquipos());
        getContentPane().add(btnListar);
    }

    private void listarEquipos() {
        txtReporte.setText("LISTADO DE CELULARES\n\n");
        imprimirEquipo(menuprincipal.modelo0, menuprincipal.precio0, menuprincipal.almacenamiento0, menuprincipal.grosor0, menuprincipal.ancho0, menuprincipal.alto0);
        imprimirEquipo(menuprincipal.modelo1, menuprincipal.precio1, menuprincipal.almacenamiento1, menuprincipal.grosor1, menuprincipal.ancho1, menuprincipal.alto1);
        imprimirEquipo(menuprincipal.modelo2, menuprincipal.precio2, menuprincipal.almacenamiento2, menuprincipal.grosor2, menuprincipal.ancho2, menuprincipal.alto2);
        imprimirEquipo(menuprincipal.modelo3, menuprincipal.precio3, menuprincipal.almacenamiento3, menuprincipal.grosor3, menuprincipal.ancho3, menuprincipal.alto3);
        imprimirEquipo(menuprincipal.modelo4, menuprincipal.precio4, menuprincipal.almacenamiento4, menuprincipal.grosor4, menuprincipal.ancho4, menuprincipal.alto4);
        txtReporte.setCaretPosition(0);
    }

    private void imprimirEquipo(String modelo, double precio, int almacenamiento, double grosor, double ancho, double alto) {
        txtReporte.append("Modelo\t\t: " + modelo + "\n");
        txtReporte.append("Precio\t\t: S/. " + precio + "\n");
        txtReporte.append("Almacenamiento\t: " + almacenamiento + " GB\n");
        txtReporte.append("Grosor\t\t: " + grosor + " cm\n");
        txtReporte.append("Ancho\t\t: " + ancho + " cm\n");
        txtReporte.append("Alto\t\t: " + alto + " cm\n\n");
    }
}
