package resistorcalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame {

    // ── Datos de colores ──────────────────────────────────────────────────────

    private static final String[] NOMBRES = {
        "Negro", "Café", "Rojo", "Naranja", "Amarillo",
        "Verde", "Azul", "Violeta", "Gris", "Blanco"
    };

    private static final String[] NOMBRES_MULTI = {
        "Negro ×1",        "Café ×10",         "Rojo ×100",
        "Naranja ×1K",     "Amarillo ×10K",    "Verde ×100K",
        "Azul ×1M",        "Violeta ×10M",     "Gris ×100M",
        "Blanco ×1G",      "Dorado ×0.1",      "Plateado ×0.01"
    };
    private static final double[] MULTIPLICADORES = {
        1, 10, 100, 1_000, 10_000, 100_000,
        1_000_000, 10_000_000, 100_000_000, 1_000_000_000, 0.1, 0.01
    };

    private static final String[] NOMBRES_TOL = {
        "Café ±1%", "Rojo ±2%", "Verde ±0.5%", "Azul ±0.25%",
        "Violeta ±0.1%", "Gris ±0.05%", "Dorado ±5%", "Plateado ±10%"
    };
    private static final double[] TOLERANCIAS = {
        1, 2, 0.5, 0.25, 0.1, 0.05, 5, 10
    };

    // ── Componentes ───────────────────────────────────────────────────────────

    private JComboBox<String> cbBanda1 = new JComboBox<>(NOMBRES);
    private JComboBox<String> cbBanda2 = new JComboBox<>(NOMBRES);
    private JComboBox<String> cbBanda3 = new JComboBox<>(NOMBRES_MULTI);
    private JComboBox<String> cbBanda4 = new JComboBox<>(NOMBRES_TOL);

    private JLabel lblResultado  = new JLabel("Valor: —");
    private JLabel lblTolerancia = new JLabel("Tolerancia: —");
    private JLabel lblRango      = new JLabel("Rango: —");

    // ── Constructor ───────────────────────────────────────────────────────────

    public VentanaPrincipal() {
        setTitle("Calculadora de Resistencias");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 8, 8));

        // Valores por defecto: Rojo-Rojo / Rojo ×100 / Dorado ±5%
        cbBanda1.setSelectedIndex(2);
        cbBanda2.setSelectedIndex(2);
        cbBanda3.setSelectedIndex(2);
        cbBanda4.setSelectedIndex(6);

        // Agregar componentes
        add(new JLabel("1ª Banda (1er dígito):"));
        add(cbBanda1);

        add(new JLabel("2ª Banda (2do dígito):"));
        add(cbBanda2);

        add(new JLabel("3ª Banda (Multiplicador):"));
        add(cbBanda3);

        add(new JLabel("4ª Banda (Tolerancia):"));
        add(cbBanda4);

        add(lblResultado);
        add(new JLabel()); // celda vacía

        add(lblTolerancia);
        add(new JLabel());

        add(lblRango);
        add(new JLabel());

        // Listeners
        ActionListener al = e -> calcular();
        cbBanda1.addActionListener(al);
        cbBanda2.addActionListener(al);
        cbBanda3.addActionListener(al);
        cbBanda4.addActionListener(al);

        // Ventana
        ((JPanel) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        calcular();
    }

    // ── Cálculo ───────────────────────────────────────────────────────────────

    private void calcular() {
        int d1  = cbBanda1.getSelectedIndex();
        int d2  = cbBanda2.getSelectedIndex();
        double multi = MULTIPLICADORES[cbBanda3.getSelectedIndex()];
        double tol   = TOLERANCIAS[cbBanda4.getSelectedIndex()];

        double ohms = (d1 * 10 + d2) * multi;

        lblResultado .setText("Valor:      " + formatOhms(ohms));
        lblTolerancia.setText("Tolerancia: ± " + tol + " %");
        lblRango     .setText("Rango:      " + formatOhms(ohms * (1 - tol/100))
                              + "  –  " + formatOhms(ohms * (1 + tol/100)));
    }

    private String formatOhms(double ohms) {
        if (ohms < 1_000)         return String.format("%.2f Ω",  ohms);
        if (ohms < 1_000_000)     return String.format("%.2f kΩ", ohms / 1_000);
        if (ohms < 1_000_000_000) return String.format("%.2f MΩ", ohms / 1_000_000);
        return                           String.format("%.2f GΩ", ohms / 1_000_000_000);
    }
}
