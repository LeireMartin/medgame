package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaConsultas extends JFrame {

    public VentanaConsultas() {
        setTitle("Consultas y Estadísticas");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnVerMedias = new JButton("Ver nota media de videojuegos");
        JButton btnFiltrarGenero = new JButton("Filtrar por género");
        JButton btnFiltrarFecha = new JButton("Filtrar por año de lanzamiento");
        JButton btnOrdenarNota = new JButton("Ordenar por nota");
        JButton btnVolver = new JButton("Volver al menú principal");

        btnVolver.addActionListener(e -> dispose());

        add(btnVerMedias);
        add(btnFiltrarGenero);
        add(btnFiltrarFecha);
        add(btnOrdenarNota);
        add(btnVolver);

        setVisible(true);
    }
}
