package vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class InicioMedGame extends JFrame {
	
	public JButton btnInicio,btnUsuario,btnJuegos, btnAgregarJuegoNuevo;

    public InicioMedGame() {
    	
    	
    	
    	definirVentana();
        
    	definirEventos();
       
        

       
    }

	private void definirVentana() {
		
		setTitle("MedGame Inicio");
        setSize(717, 410);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        JButton btnInicio = new JButton("Inicio");
        btnInicio.setBounds(10, 11, 183, 45);
        JButton btnUsuario = new JButton("Usuario");
        btnUsuario.setBounds(396, 11, 183, 45);
        JButton btnJuegos = new JButton("Juegos");
        btnJuegos.setBounds(203, 11, 183, 45);
        btnAgregarJuegoNuevo = new JButton("+");
        btnAgregarJuegoNuevo.setBounds(602, 11, 77, 45);
        
        getContentPane().add(btnInicio);
        getContentPane().add(btnUsuario);
        getContentPane().add(btnJuegos);
        
       
        getContentPane().add(btnAgregarJuegoNuevo);

        setVisible(true);
		
		
	}
	private void definirEventos() {
		
		
        

        

        btnUsuario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaUsuario();
            }
        });

        btnJuegos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaJuegos();
            }
        });
        btnAgregarJuegoNuevo.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
		
	}
}
