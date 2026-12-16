package ventanas;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;

public class Acercade extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Acercade frame = new Acercade();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Acercade() {
        setTitle("Acerca de Tienda");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 380, 290);
        getContentPane().setLayout(null);

        JLabel lblTitulo = new JLabel("Tienda de Celulares", SwingConstants.CENTER);
        lblTitulo.setBounds(20, 32, 325, 30);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
        getContentPane().add(lblTitulo);

        JLabel lblAutores = new JLabel("Autores", SwingConstants.CENTER);
        lblAutores.setBounds(20, 68, 325, 22);
        lblAutores.setFont(new Font("Tahoma", Font.BOLD, 15));
        getContentPane().add(lblAutores);

        agregarIntegrante("Integrante 1 (Coordinador)", 100);
        agregarIntegrante("Integrante 2", 124);
        agregarIntegrante("Integrante 3", 148);
        agregarIntegrante("Integrante 4", 172);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(135, 210, 95, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);
        
        JLabel lblJulioAugustoGabriel = new JLabel("Julio Augusto Gabriel Mejia Ramirez", SwingConstants.CENTER);
        lblJulioAugustoGabriel.setBounds(20, 132, 325, 20);
        getContentPane().add(lblJulioAugustoGabriel);
    }

    private void agregarIntegrante(String nombre, int y) {
        JLabel lbl = new JLabel("Ramos Guevara Valentino Del Piero", SwingConstants.CENTER);
        lbl.setBounds(20, 101, 325, 20);
        getContentPane().add(lbl);
    }
}
