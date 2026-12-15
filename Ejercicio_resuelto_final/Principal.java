package com.mycompany.actividad_final;

import javax.swing.SwingUtilities;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            VentanaContactos ventana = new VentanaContactos();
            ventana.setVisible(true);
        });
    }
}