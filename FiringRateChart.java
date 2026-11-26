package eiBalanceSimulator;

import javax.swing.*;
import java.awt.*;

public class FiringRateChart extends JPanel {

    private double[] rates = new double[10];

    public FiringRateChart() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder(
            "Neuron Firing Rate Analysis"
        ));
    }

    public void setRates(double[] newRates) {
        rates = newRates.clone();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();

        int left = 45;
        int bottom = height - 55;
        int top = 45;

        int chartHeight = bottom - top;

        g2.setColor(Color.BLACK);
        g2.drawLine(left, top, left, bottom);
        g2.drawLine(left, bottom, width - 15, bottom);

        // Y-axis labels
        for (int i = 0; i <= 100; i += 20) {

            int y = bottom - (i * chartHeight / 100);

            g2.drawString(i + "%", 5, y + 5);

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(left, y, width - 15, y);

            g2.setColor(Color.BLACK);
        }

        // Draw neuron bars
        int availableWidth = width - left - 25;
        int barWidth = Math.max(8, availableWidth / 15);

        for (int i = 0; i < rates.length; i++) {

            int x = left + 15 + i * (availableWidth / 11);

            int barHeight =
                (int) (rates[i] * chartHeight / 100);

            g2.setColor(
                i == 8 || i == 9
                ? new Color(220, 90, 90)
                : new Color(60, 130, 210)
            );

            g2.fillRect(
                x,
                bottom - barHeight,
                barWidth,
                barHeight
            );

            g2.setColor(Color.BLACK);

            g2.drawString(
                "N" + (i + 1),
                x,
                bottom + 18
            );

            g2.drawString(
                (int) rates[i] + "%",
                x,
                bottom - barHeight - 5
            );
        }
    }
}
