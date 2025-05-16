package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import excepciones.CamposVaciosException;
import excepciones.YearException;
import modelo.Videojuego;
import servicios.VideojuegoServicio;

public class AgregarJuegoNuevo extends JFrame {

    private JTextField txtNombre, txtGenero, txtAno, txtNota;

    public AgregarJuegoNuevo() {
        setTitle("Agregar nuevo videojuego");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 1, 187, 43);
        JLabel lblGenero = new JLabel("Género:");
        lblGenero.setBounds(0, 54, 187, 43);
        JLabel lblAno = new JLabel("Año publicación:");
        lblAno.setBounds(0, 107, 187, 43);
        JLabel lblNota = new JLabel("Nota media inicial:");
        lblNota.setBounds(0, 160, 187, 43);

        txtNombre = new JTextField();
        txtNombre.setBounds(197, 1, 187, 43);
        txtGenero = new JTextField();
        txtGenero.setBounds(197, 54, 187, 43);
        txtAno = new JTextField();
        txtAno.setBounds(197, 107, 187, 43);
        txtNota = new JTextField();
        txtNota.setBounds(197, 160, 187, 43);

        JButton btnGuardar = new JButton("Guardar videojuego");
        btnGuardar.setBounds(0, 213, 187, 43);
        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(197, 213, 187, 43);
        getContentPane().setLayout(null);

        getContentPane().add(lblNombre);
        getContentPane().add(txtNombre);
        getContentPane().add(lblGenero);
        getContentPane().add(txtGenero);
        getContentPane().add(lblAno);
        getContentPane().add(txtAno);
        getContentPane().add(lblNota);
        getContentPane().add(txtNota);
        getContentPane().add(btnGuardar);
        getContentPane().add(btnVolver);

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
