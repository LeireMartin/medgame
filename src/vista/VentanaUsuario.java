package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaUsuario extends JFrame {

    public VentanaUsuario() {
        setTitle("Panel de Usuario");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        JButton btnPonerNota = new JButton("Poner o editar nota de videojuego");
        JButton btnEditarDatos = new JButton("Editar datos personales");
        JButton btnEliminarNota = new JButton("Eliminar nota de videojuego");
        JButton btnVolver = new JButton("Volver al menú principal");

        btnVolver.addActionListener(e -> dispose());

        add(btnPonerNota);
        add(btnEditarDatos);
        add(btnEliminarNota);
        add(btnVolver);

        setVisible(true);
    }
}
