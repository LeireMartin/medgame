package vista;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import dao.ConexionBD;
import modelo.Usuario;
import modelo.Videojuego;
import servicios.UsuarioServicio;
import servicios.VideojuegoServicio;

public class Main {

    public static void main(String[] args) throws SQLException {
        System.out.println("MEDGAME");
        /*Connection conexion = ConexionBD.getConnection();
        if (conexion != null) {
            System.out.println("✅ Conexión a la base de datos establecida correctamente.");
            try {
                conexion.close();
                System.out.println("🔌 Conexión cerrada correctamente.");
            } catch (Exception e) {
                System.out.println("⚠️ Error al cerrar la conexión: " + e.getMessage());
            }
        } else {
            System.out.println("❌ No se pudo establecer la conexión.");
        }*/

        /* 
        //OBTENER LISTA DE VIDEOJUEGOS
        VideojuegoServicio vs = new VideojuegoServicio();
        System.out.println("LISTA DE VIDEOJUEGOS");
        List<Videojuego> videojuegos = vs.obtenerJuegos("SELECT * FROM videojuegos");
            videojuegos.stream().forEach(System.out::println);
            System.out.println();

        //OBTENER LISTA DE USUARIOS
        UsuarioServicio us = new UsuarioServicio();
        try {
            System.out.println("LISTA DE USUARIOS");
            List<Usuario> usuarios = us.obtenerUsuarios("SELECT * FROM usuarios");
            usuarios.stream().forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace(); 
        }*/

        InicioMedGame frm = new InicioMedGame();
        
    }

}
