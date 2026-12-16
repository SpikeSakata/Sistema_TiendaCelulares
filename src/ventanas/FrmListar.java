package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.FrmPrincipal;

public class FrmListar extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextArea txtReporte;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmListar frame = new FrmListar();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmListar() {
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
        imprimirEquipo(FrmPrincipal.modelo0, FrmPrincipal.precio0, FrmPrincipal.almacenamiento0, FrmPrincipal.grosor0, FrmPrincipal.ancho0, FrmPrincipal.alto0);
        imprimirEquipo(FrmPrincipal.modelo1, FrmPrincipal.precio1, FrmPrincipal.almacenamiento1, FrmPrincipal.grosor1, FrmPrincipal.ancho1, FrmPrincipal.alto1);
        imprimirEquipo(FrmPrincipal.modelo2, FrmPrincipal.precio2, FrmPrincipal.almacenamiento2, FrmPrincipal.grosor2, FrmPrincipal.ancho2, FrmPrincipal.alto2);
        imprimirEquipo(FrmPrincipal.modelo3, FrmPrincipal.precio3, FrmPrincipal.almacenamiento3, FrmPrincipal.grosor3, FrmPrincipal.ancho3, FrmPrincipal.alto3);
        imprimirEquipo(FrmPrincipal.modelo4, FrmPrincipal.precio4, FrmPrincipal.almacenamiento4, FrmPrincipal.grosor4, FrmPrincipal.ancho4, FrmPrincipal.alto4);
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
