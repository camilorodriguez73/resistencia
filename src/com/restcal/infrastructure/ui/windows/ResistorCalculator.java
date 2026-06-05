package com.restcal.infrastructure.ui.windows;

import com.restcal.domain.entities.LogicResistor;
import com.restcal.domain.entities.ResistorColors;
import com.restcal.infrastructure.ui.components.ColorRender;

import javax.swing.*;
import java.awt.*;

public class ResistorCalculator extends JFrame {

    private JComboBox<ResistorColors> cb1, cb2, cb3, cb4;
    private JLabel lblResultado, lblTolerancia;
    private ColorRender renderPanel;
    private LogicResistor logica;

    // Colores válidos para banda 1 y 2 (solo con dígito >= 0)
    private static final ResistorColors[] DIGIT_COLORS = {
            ResistorColors.NEGRO, ResistorColors.CAFE, ResistorColors.ROJO,
            ResistorColors.NARANJA, ResistorColors.AMARILLO, ResistorColors.VERDE,
            ResistorColors.AZUL, ResistorColors.VIOLETA, ResistorColors.GRIS,
            ResistorColors.BLANCO
    };

    // Colores válidos para multiplicador (banda 3)
    private static final ResistorColors[] MULT_COLORS = {
            ResistorColors.NEGRO, ResistorColors.CAFE, ResistorColors.ROJO,
            ResistorColors.NARANJA, ResistorColors.AMARILLO, ResistorColors.VERDE,
            ResistorColors.AZUL, ResistorColors.VIOLETA, ResistorColors.GRIS,
            ResistorColors.BLANCO, ResistorColors.DORADO, ResistorColors.PLATEADO
    };

    // Colores válidos para tolerancia (banda 4)
    private static final ResistorColors[] TOL_COLORS = {
            ResistorColors.CAFE, ResistorColors.ROJO, ResistorColors.VERDE,
            ResistorColors.AZUL, ResistorColors.VIOLETA, ResistorColors.GRIS,
            ResistorColors.DORADO, ResistorColors.PLATEADO
    };

    public ResistorCalculator() {
        setTitle("Calculadora Resistencia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        initUI();
        pack();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        main.setBackground(Color.WHITE);

        // Panel resistencia
        renderPanel = new ColorRender();
        main.add(renderPanel, BorderLayout.NORTH);

        // Panel combos
        JPanel combosPanel = new JPanel(new GridLayout(2, 4, 8, 4));
        combosPanel.setBackground(Color.WHITE);
        combosPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 4, 0));

        String[] etiquetas = {"Banda 1\n(dígito 1)", "Banda 2\n(dígito 2)", "Banda 3\n(multiplicador)", "Banda 4\n(tolerancia)"};
        for (String lbl : etiquetas) {
            JLabel l = new JLabel("<html><center>" + lbl.replace("\n", "<br>") + "</center></html>", SwingConstants.CENTER);
            l.setFont(new Font("SansSerif", Font.PLAIN, 11));
            combosPanel.add(l);
        }

        cb1 = crearCombo(DIGIT_COLORS);
        cb2 = crearCombo(DIGIT_COLORS);
        cb3 = crearCombo(MULT_COLORS);
        cb4 = crearCombo(TOL_COLORS);

        cb1.setSelectedItem(ResistorColors.CAFE);
        cb2.setSelectedItem(ResistorColors.NEGRO);
        cb3.setSelectedItem(ResistorColors.ROJO);
        cb4.setSelectedItem(ResistorColors.DORADO);

        combosPanel.add(cb1);
        combosPanel.add(cb2);
        combosPanel.add(cb3);
        combosPanel.add(cb4);

        main.add(combosPanel, BorderLayout.CENTER);

        // Panel resultado
        JPanel resultPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        resultPanel.setBackground(Color.WHITE);

        lblResultado  = new JLabel("Resistencia: —", SwingConstants.CENTER);
        lblTolerancia = new JLabel("Tolerancia: —", SwingConstants.CENTER);
        lblResultado.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTolerancia.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btnCalcular.addActionListener(e -> calcular());

        resultPanel.add(lblResultado);
        resultPanel.add(lblTolerancia);
        resultPanel.add(btnCalcular);
        resultPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        main.add(resultPanel, BorderLayout.SOUTH);
        setContentPane(main);
    }

    private JComboBox<ResistorColors> crearCombo(ResistorColors[] opciones) {
        JComboBox<ResistorColors> cb = new JComboBox<>(opciones);
        cb.setRenderer(new ColorComboRenderer());
        return cb;
    }

    private void calcular() {
        ResistorColors b1 = (ResistorColors) cb1.getSelectedItem();
        ResistorColors b2 = (ResistorColors) cb2.getSelectedItem();
        ResistorColors b3 = (ResistorColors) cb3.getSelectedItem();
        ResistorColors b4 = (ResistorColors) cb4.getSelectedItem();

        logica = new LogicResistor(b1, b2, b3, b4);
        double valor = logica.calcularResistencia();

        lblResultado.setText("Resistencia: " + logica.formatearValor(valor));
        lblTolerancia.setText("Tolerancia: " + logica.getTolerancia());
        renderPanel.setBandas(b1, b2, b3, b4);
    }

    // Renderer que muestra el color de fondo en el combo
    private static class ColorComboRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                      int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof ResistorColors) {
                ResistorColors rc = (ResistorColors) value;
                setBackground(rc.getColor());
                // texto en blanco o negro según luminancia
                int r = rc.getColor().getRed(), g2 = rc.getColor().getGreen(), b = rc.getColor().getBlue();
                setForeground((0.299*r + 0.587*g2 + 0.114*b) > 140 ? Color.BLACK : Color.WHITE);
                setText(rc.getNombre());
            }
            return this;
        }
    }
}
