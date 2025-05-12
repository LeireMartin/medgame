package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaAdminMenu extends JFrame {

    public VentanaAdminMenu(JFrame ventanaPrincipal) {
        setTitle("Panel Administrador");
        setSize(300, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1)); // Cambiado a 4 filas

        JButton btnAgregar = new JButton("Agregar videojuego");
        JButton btnEliminar = new JButton("Eliminar videojuego");
        JButton btnEliminarUsuario = new JButton("Eliminar usuario");
        JButton btnVolver = new JButton("Volver");

        btnAgregar.addActionListener(e -> new VentanaAdmin().setVisible(true));
        btnEliminar.addActionListener(e -> new VentanaEliminarJuego().setVisible(true));
        btnEliminarUsuario.addActionListener(e -> {
            try {
                new VentanaEliminarUsuario().setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al abrir la ventana: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace(); // útil para depuración
            }
        });

        btnVolver.addActionListener(e -> dispose());

        add(btnAgregar);
        add(btnEliminar);
        add(btnEliminarUsuario); // Añadido aquí también
        add(btnVolver);
    }
}
