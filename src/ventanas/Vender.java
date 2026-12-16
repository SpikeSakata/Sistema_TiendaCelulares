package ventanas;

import java.awt.EventQueue;
import javax.swing.*;
import tienda.menuprincipal;

public class Vender extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> cboModelo;
    private JTextField txtPrecio, txtCantidad;
    private JTextArea txtBoleta;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Vender frame = new Vender();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Vender() {
        setTitle("Vender");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 360);
        getContentPane().setLayout(null);

        JLabel lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(20, 20, 80, 20);
        getContentPane().add(lblModelo);

        cboModelo = new JComboBox<>(new String[] {
            menuprincipal.modelo0, menuprincipal.modelo1, menuprincipal.modelo2,
            menuprincipal.modelo3, menuprincipal.modelo4
        });
        cboModelo.setBounds(105, 17, 195, 25);
        cboModelo.addActionListener(e -> mostrarPrecioUnitario());
        getContentPane().add(cboModelo);

        JLabel lblPrecio = new JLabel("Precio (S/):");
        lblPrecio.setBounds(20, 55, 80, 20);
        getContentPane().add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(105, 52, 195, 25);
        txtPrecio.setEditable(false);
        getContentPane().add(txtPrecio);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 90, 80, 20);
        getContentPane().add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(105, 87, 195, 25);
        menuprincipal.restringirSoloEnteros(txtCantidad);
        getContentPane().add(txtCantidad);

        JButton btnVender = new JButton("Vender");
        btnVender.setBounds(320, 17, 95, 25);
        btnVender.addActionListener(e -> procesarVenta());
        getContentPane().add(btnVender);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(320, 52, 95, 25);
        btnCerrar.addActionListener(e -> dispose());
        getContentPane().add(btnCerrar);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 130, 395, 175);
        getContentPane().add(scrollPane);

        txtBoleta = new JTextArea();
        txtBoleta.setEditable(false);
        scrollPane.setViewportView(txtBoleta);

        mostrarPrecioUnitario();
    }

    private void mostrarPrecioUnitario() {
        txtPrecio.setText(String.valueOf(obtenerPrecio(cboModelo.getSelectedIndex())));
    }

    private void procesarVenta() {
        if (txtCantidad.getText().trim().isEmpty()) {
            menuprincipal.mostrarError(this, "Ingrese una cantidad antes de vender.");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) {
                menuprincipal.mostrarError(this, "La cantidad debe ser un número entero mayor a cero.");
                return;
            }
        } catch (NumberFormatException ex) {
            menuprincipal.mostrarError(this, "Ingrese una cantidad entera válida (sin letras).");
            return;
        }

        int indice = cboModelo.getSelectedIndex();
        String modelo = obtenerModelo(indice);
        double precio = obtenerPrecio(indice);
        double importeCompra = calcularImporteCompra(precio, cantidad);
        double importeDescuento = calcularImporteDescuento(importeCompra, cantidad);
        double importePagar = calcularImportePagar(importeCompra, importeDescuento);
        String obsequio = determinarObsequio(cantidad);

        mostrarBoleta(modelo, precio, cantidad, importeCompra, importeDescuento, importePagar, obsequio);
        registrarAvanceVentas(importePagar);
    }

    private String obtenerModelo(int indice) {
        switch (indice) {
            case 0: return menuprincipal.modelo0;
            case 1: return menuprincipal.modelo1;
            case 2: return menuprincipal.modelo2;
            case 3: return menuprincipal.modelo3;
            default: return menuprincipal.modelo4;
        }
    }

    private double obtenerPrecio(int indice) {
        switch (indice) {
            case 0: return menuprincipal.precio0;
            case 1: return menuprincipal.precio1;
            case 2: return menuprincipal.precio2;
            case 3: return menuprincipal.precio3;
            default: return menuprincipal.precio4;
        }
    }

    private double calcularImporteCompra(double precio, int cantidad) {
        return precio * cantidad;
    }

    private double calcularImporteDescuento(double importeCompra, int cantidad) {
        double porcentaje;
        if (cantidad <= 5) {
            porcentaje = menuprincipal.porcentaje1;
        } else if (cantidad <= 10) {
            porcentaje = menuprincipal.porcentaje2;
        } else if (cantidad <= 15) {
            porcentaje = menuprincipal.porcentaje3;
        } else {
            porcentaje = menuprincipal.porcentaje4;
        }
        return importeCompra * (porcentaje / 100.0);
    }

    private double calcularImportePagar(double importeCompra, double importeDescuento) {
        return importeCompra - importeDescuento;
    }

    private String determinarObsequio(int cantidad) {
        if (cantidad == 1) {
            return menuprincipal.obsequio1;
        } else if (cantidad <= 5) {
            return menuprincipal.obsequio2;
        } else {
            return menuprincipal.obsequio3;
        }
    }

    private void mostrarBoleta(String modelo, double precio, int cantidad,
                               double impCompra, double impDescuento, double impPagar, String obsequio) {
        txtBoleta.setText("BOLETA DE VENTA\n\n");
        txtBoleta.append(String.format("Modelo\t\t: %s\n", modelo));
        txtBoleta.append(String.format("Precio\t\t: S/. %.2f\n", precio));
        txtBoleta.append(String.format("Cantidad\t\t: %d\n", cantidad));
        txtBoleta.append(String.format("Importe Compra\t: S/. %.2f\n", impCompra));
        txtBoleta.append(String.format("Importe Descuento\t: S/. %.2f\n", impDescuento));
        txtBoleta.append(String.format("Importe a Pagar\t: S/. %.2f\n", impPagar));
        txtBoleta.append(String.format("Obsequio\t\t: %s\n", obsequio));
    }

    private void registrarAvanceVentas(double importePagar) {
        menuprincipal.contadorVentas++;
        menuprincipal.importeTotalGeneral += importePagar;

        if (menuprincipal.contadorVentas % 5 == 0) {
            double porcentajeCuota = (menuprincipal.importeTotalGeneral / menuprincipal.cuotaDiaria) * 100.0;
            String mensaje = String.format(
                "Venta Nro. %d\nImporte total general acumulado : S/. %.2f\nPorcentaje de la cuota diaria : %.2f%%",
                menuprincipal.contadorVentas, menuprincipal.importeTotalGeneral, porcentajeCuota
            );
            JOptionPane.showMessageDialog(this, mensaje, "Avance de ventas", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
