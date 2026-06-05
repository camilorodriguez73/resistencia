package com.restcal.infrastructure.ui.components;

import com.restcal.domain.entities.ResistorColors;

import javax.swing.*;
import java.awt.*;

public class ColorRender extends JPanel {

    private ResistorColors banda1 = ResistorColors.NEGRO;
    private ResistorColors banda2 = ResistorColors.NEGRO;
    private ResistorColors banda3 = ResistorColors.NEGRO;
    private ResistorColors banda4 = ResistorColors.DORADO;

    public ColorRender() {
        setPreferredSize(new Dimension(420, 110));
        setBackground(new Color(245, 245, 245));
    }

    public void setBandas(ResistorColors b1, ResistorColors b2, ResistorColors b3, ResistorColors b4) {
        this.banda1 = b1;
        this.banda2 = b2;
        this.banda3 = b3;
        this.banda4 = b4;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int cx = w / 2;
        int cy = h / 2;

        // Cables
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(0, cy, 75, cy);
        g2.drawLine(w - 75, cy, w, cy);

        // Cuerpo de la resistencia
        int bx = 75, by = cy - 28, bw = w - 150, bh = 56;
        g2.setColor(new Color(212, 184, 150));
        g2.fillRoundRect(bx, by, bw, bh, 20, 20);
        g2.setColor(new Color(176, 149, 106));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(bx, by, bw, bh, 20, 20);

        // Posiciones de las 4 bandas
        int[] xPos = {
                bx + 35,
                bx + 75,
                bx + 115,
                bx + bw - 55
        };

        ResistorColors[] bandas = {banda1, banda2, banda3, banda4};
        for (int i = 0; i < 4; i++) {
            g2.setColor(bandas[i].getColor());
            g2.fillRect(xPos[i], by, 25, bh);
            // borde sutil
            g2.setColor(new Color(0, 0, 0, 40));
            g2.setStroke(new BasicStroke(0.5f));
            g2.drawRect(xPos[i], by, 25, bh);
        }

        // Redibujar borde del cuerpo encima de las bandas
        g2.setColor(new Color(176, 149, 106));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(bx, by, bw, bh, 20, 20);
    }
}
