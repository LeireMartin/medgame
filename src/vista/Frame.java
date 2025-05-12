package vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class Frame extends JFrame {

    public Frame() {
        setTitle("Simulador de Videojuegos");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel titulo = new JLabel("Bienvenido al Simulador de Videojuegos", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        add(titulo);

        JButton btnAdmin = new JButton("Panel de Administrador");
        JButton btnUsuario = new JButton("Panel de Usuario");
        JButton btnConsultas = new JButton("Consultas / Estadísticas");

        btnAdmin.addActionListener(e -> new VentanaAdminMenu(this).setVisible(true));

        btnUsuario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaUsuario();
            }
        });

        btnConsultas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaConsultas();
            }
        });

        add(btnAdmin);
        add(btnUsuario);
        add(btnConsultas);

        setVisible(true);
    }
}
