package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

import modelo.Videojuego;
import servicios.VideojuegoServicio;

public class VentanaEliminarJuego extends JFrame {

    private JComboBox<Videojuego> comboJuegos;

    public VentanaEliminarJuego() {
        setTitle("Eliminar Videojuego");
        setSize(400, 150);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        comboJuegos = new JComboBox<>();
        cargarVideojuegos();

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarSeleccionado());

        add(comboJuegos, BorderLayout.CENTER);
        add(btnEliminar, BorderLayout.SOUTH);
    }

    private void cargarVideojuegos() {
        try {
            VideojuegoServicio servicio = new VideojuegoServicio();
            List<Videojuego> lista = servicio.obtenerJuegos("SELECT * FROM videojuegos");
            for (Videojuego v : lista) {
                comboJuegos.addItem(v);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar videojuegos: " + e.getMessage());
        }
    }

    private void eliminarSeleccionado() {
        Videojuego seleccionado = (Videojuego) comboJuegos.getSelectedItem();
        if (seleccionado != null) {
            try {
                VideojuegoServicio servicio = new VideojuegoServicio();
                servicio.eliminarVideojuego(seleccionado.getId());
                JOptionPane.showMessageDialog(this, "Videojuego eliminado.");
                comboJuegos.removeItem(seleccionado);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}
