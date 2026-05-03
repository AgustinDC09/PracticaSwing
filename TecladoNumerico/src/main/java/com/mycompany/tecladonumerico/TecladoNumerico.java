/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tecladonumerico;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Agustin Diaz
 */

public class TecladoNumerico extends JFrame {
    public TecladoNumerico() {
        super("Teclado Grid");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Mejora: Solo cierra esta ventana [5]
        setLocationRelativeTo(null);

        Container cp = getContentPane();
        // GridLayout de 4 filas y 3 columnas con separación de 5px [6, 8]
        GridLayout gl = new GridLayout(4, 3, 5, 5); 
        cp.setLayout(gl);

        // Creación de botones en bucle [8]
        for (int i = 1; i <= 9; i++) {
            cp.add(new JButton(String.valueOf(i)));
        }
        cp.add(new JButton("*"));
        cp.add(new JButton("0"));
        cp.add(new JButton("#"));
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TecladoNumerico().setVisible(true);
        });
    }
}