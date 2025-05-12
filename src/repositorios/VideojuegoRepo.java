package repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ConexionBD;
import excepciones.CamposVaciosException;
import excepciones.YearException;
import modelo.Videojuego;

public class VideojuegoRepo {

    public List<Videojuego> obtenerJuegos(String sql) throws SQLException {
      List<Videojuego> videojuegos = new ArrayList<>();

    try (Connection conn = ConexionBD.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            String genero = rs.getString("genero");
            int ano_pub = rs.getInt("año_lanzamiento");
            //double notaMedia = rs.getDouble("notaMedia");

            try {
                Videojuego videojuego = new Videojuego(id, nombre, genero, ano_pub);
                videojuegos.add(videojuego);
            } catch (CamposVaciosException | YearException e) {
                System.err.println("Error al crear videojuego: " + e.getMessage());
                // Puedes omitir el videojuego, o loguear el error según tu lógica
            }
        }
    }

    return videojuegos;
}

public void insertarVideojuego(Videojuego v) throws SQLException {
    String sql = "INSERT INTO videojuegos (nombre, genero, año_lanzamiento, notaMedia) VALUES (?, ?, ?, ?)";
    
    try (Connection conn = ConexionBD.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, v.getNombre());
        ps.setString(2, v.getGenero());
        ps.setInt(3, v.getAno_pub());
        ps.setDouble(4, v.getNotaMedia());
        
        ps.executeUpdate();
    }
}

public void eliminarVideojuego(int id) throws SQLException {
    String sql = "DELETE FROM videojuegos WHERE id = ?";
    try (Connection conn = ConexionBD.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}



}
