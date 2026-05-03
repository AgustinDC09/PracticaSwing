/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ventanasaludar;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Agustin Diaz
 */

public class VentanaSaludar extends JFrame {
    public VentanaSaludar() {
        // Inicialización base [4, 5]
        super("App de Saludo Mejorada");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Mejora personal: Centrar la ventana (Información externa)
        setLocationRelativeTo(null);
        
        // Configuración del contenedor [2]
        Container cp = getContentPane();
        cp.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Mejora: Ajuste de gaps [6]

        // Componentes [1, 2]
        JLabel etiqueta = new JLabel("Ingresa tu nombre:");
        JTextField txtNombre = new JTextField(15);
        JButton btnSaludar = new JButton("¡Saludar!");
        
        // Mejora personal: Agregar un ToolTip (Información externa)
        btnSaludar.setToolTipText("Haz clic para recibir un saludo");

        // Acción del botón usando Posibilidad 2 (Clase interna) [7]
        btnSaludar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, escribe algo.", "Error", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "¡Hola, " + nombre + "!", "Saludo", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        cp.add(etiqueta);
        cp.add(txtNombre);
        cp.add(btnSaludar);
    }

    public static void main(String[] args) {
        new VentanaSaludar().setVisible(true); // Hacer visible la ventana [1, 4]
    }
}