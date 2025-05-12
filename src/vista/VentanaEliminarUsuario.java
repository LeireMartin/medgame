package vista;

import javax.swing.*;

import excepciones.CamposVaciosException;
import excepciones.DniException;
import excepciones.GmailException;
import excepciones.TelefonoException;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

import modelo.Usuario;
import servicios.UsuarioServicio;

public class VentanaEliminarUsuario extends JFrame {

    private JComboBox<Usuario> comboUsuarios;

    public VentanaEliminarUsuario() throws CamposVaciosException, DniException, GmailException, TelefonoException {
        setTitle("Eliminar Usuario");
        setSize(400, 150);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        comboUsuarios = new JComboBox<>();
        cargarUsuarios();

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarSeleccionado());

        add(comboUsuarios, BorderLayout.CENTER);
        add(btnEliminar, BorderLayout.SOUTH);
    }

    private void cargarUsuarios() throws CamposVaciosException, DniException, GmailException, TelefonoException {
        try {
            UsuarioServicio servicio = new UsuarioServicio();
            List<Usuario> lista = servicio.obtenerUsuarios("SELECT * FROM usuarios");
            for (Usuario u : lista) {
                comboUsuarios.addItem(u);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage());
        }
    }

    private void eliminarSeleccionado() {
        Usuario seleccionado = (Usuario) comboUsuarios.getSelectedItem();
        if (seleccionado != null) {
            try {
                UsuarioServicio servicio = new UsuarioServicio();
                servicio.eliminarUsuario(seleccionado.getId());
                JOptionPane.showMessageDialog(this, "Usuario eliminado.");
                comboUsuarios.removeItem(seleccionado);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}
