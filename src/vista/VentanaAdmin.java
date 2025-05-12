package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import excepciones.CamposVaciosException;
import excepciones.YearException;
import modelo.Videojuego;
import servicios.VideojuegoServicio;

public class VentanaAdmin extends JFrame {

    private JTextField txtNombre, txtGenero, txtAno, txtNota;

    public VentanaAdmin() {
        setTitle("Agregar nuevo videojuego");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblGenero = new JLabel("Género:");
        JLabel lblAno = new JLabel("Año publicación:");
        JLabel lblNota = new JLabel("Nota media inicial:");

        txtNombre = new JTextField();
        txtGenero = new JTextField();
        txtAno = new JTextField();
        txtNota = new JTextField();

        JButton btnGuardar = new JButton("Guardar videojuego");
        JButton btnVolver = new JButton("Volver");

        add(lblNombre);
        add(txtNombre);
        add(lblGenero);
        add(txtGenero);
        add(lblAno);
        add(txtAno);
        add(lblNota);
        add(txtNota);
        add(btnGuardar);
        add(btnVolver);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarVideojuego();
            }
        });

        btnVolver.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void guardarVideojuego() {
        try {
            String nombre = txtNombre.getText();
            String genero = txtGenero.getText();
            int ano = Integer.parseInt(txtAno.getText());
            double nota = Double.parseDouble(txtNota.getText());

            // ID será 0 ya que se autogenera
            Videojuego v = new Videojuego(0, nombre, genero, ano, nota);
            VideojuegoServicio servicio = new VideojuegoServicio();
            servicio.insertarVideojuego(v);
            JOptionPane.showMessageDialog(this, "🎮 Videojuego añadido correctamente");

            // Limpiar campos
            txtNombre.setText("");
            txtGenero.setText("");
            txtAno.setText("");
            txtNota.setText("");

        } catch (CamposVaciosException | YearException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Formato incorrecto en año o nota.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
