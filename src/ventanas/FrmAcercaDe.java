package ventanas;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;

public class FrmAcercaDe extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmAcercaDe frame = new FrmAcercaDe();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmAcercaDe() {
        setTitle("Acerca de Tienda");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 380, 290);
        getContentPane().setLayout(null);

        JLabel lblTitulo = new JLabel("Tienda 1.0", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitulo.setBounds(20, 15, 325, 30);
        getContentPane().add(lblTitulo);

        JSeparator separator = new JSeparator();
        separator.setBounds(20, 55, 325, 5);
        getContentPane().add(separator);

        JLabel lblAutores = new JLabel("Autores", SwingConstants.CENTER);
        lblAutores.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAutores.setBounds(20, 68, 325, 22);
        getContentPane().add(lblAutores);

        agregarIntegrante("Integrante 1 (Coordinador)", 100);
        agregarIntegrante("Integrante 2", 124);
        agregarIntegrante("Integrante 3", 148);
        agregarIntegrante("Integrante 4", 172);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(135, 210, 95, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);
    }

    private void agregarIntegrante(String nombre, int y) {
        JLabel lbl = new JLabel(nombre, SwingConstants.CENTER);
        lbl.setBounds(20, y, 325, 20);
        getContentPane().add(lbl);
    }
}
