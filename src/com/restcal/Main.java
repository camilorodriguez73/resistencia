package com.restcal;

import com.restcal.infrastructure.ui.windows.ResistorCalculator;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ResistorCalculator ventana = new ResistorCalculator();
            ventana.setVisible(true);
        });
    }
}
