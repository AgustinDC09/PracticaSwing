/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.formularioregistro;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author Agustin Diaz
 */
public class FormularioRegistro extends JFrame {
    private JTextField txtDni, txtTel;
    private JLabel lblError;
    private JButton btnContinuar;

    public FormularioRegistro() {
        super("Validación de Datos");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); // Uso de BorderLayout [13]

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 10)); // Layout complejo [13, 14]
        
        txtDni = new JTextField();
        txtTel = new JTextField();
        lblError = new JLabel("DNI debe tener 8 dígitos");
        lblError.setForeground(Color.RED);
        lblError.setVisible(false); // Invisible por defecto [12, 15]
        
        btnContinuar = new JButton("Continuar");

        // 1. Validación de caracteres: Solo números en DNI [11, 16]
        txtDni.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent evt) {
                char c = evt.getKeyChar();
                if (c < '0' || c > '9') { // Rango 48-57 en ASCII [16]
                    evt.consume(); // Ignorar caracter [11, 16]
                }
            }
        });

        // 2. Validación de Foco: Largo del DNI [12, 17]
        txtDni.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent evt) {
                if (txtDni.getText().length() != 8) {
                    lblError.setVisible(true);
                    txtDni.setBackground(Color.RED); // Fondo rojo si hay error [17]
                    btnContinuar.setEnabled(false);
                } else {
                    lblError.setVisible(false);
                    txtDni.setBackground(Color.WHITE); // Blanco si está OK [17, 18]
                    btnContinuar.setEnabled(true);
                }
            }
        });

        panelCampos.add(new JLabel("DNI:"));
        panelCampos.add(txtDni);
        panelCampos.add(new JLabel("Teléfono:"));
        panelCampos.add(txtTel);
        panelCampos.add(new JLabel("Estado:"));
        panelCampos.add(lblError);

        add(panelCampos, BorderLayout.CENTER);
        add(btnContinuar, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormularioRegistro().setVisible(true);
        });
    }
}

