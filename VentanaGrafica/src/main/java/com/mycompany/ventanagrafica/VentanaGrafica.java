/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ventanagrafica;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Agustin Diaz
 */
public class VentanaGrafica extends JFrame {
    public VentanaGrafica() {
        super("Dibujo de Gráficos");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new PanelSolMejorado());
        setLocationRelativeTo(null);
    }

    class PanelSolMejorado extends JPanel {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g); // Importante llamar al padre [19]
            
            // Mejora personal: Fondo celeste (Cielo)
            this.setBackground(new Color(135, 206, 235));

            // Dibujo del Sol [21]
            g.setColor(Color.ORANGE);
            g.fillOval(100, 100, 200, 200);

            // Rayos del sol [21]
            for (double d = 0; d < 2 * Math.PI; d += 0.1) {
                int xEnd = (int) (200 + 150 * Math.cos(d));
                int yEnd = (int) (200 + 150 * Math.sin(d));
                g.drawLine(200, 200, xEnd, yEnd);
            }

            // Cara del sol [21]
            g.setColor(Color.BLACK);
            g.drawArc(150, 150, 100, 100, 230, 80); // Sonrisa
            g.fillOval(150, 150, 20, 20); // Ojo izq
            g.fillOval(230, 150, 20, 20); // Ojo der
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaGrafica().setVisible(true);
        });
    }
}
