package repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ConexionBD;
import excepciones.CamposVaciosException;
import excepciones.DniException;
import excepciones.GmailException;
import excepciones.TelefonoException;
import modelo.Usuario;

public class UsuarioRepo {

    public List<Usuario> obtenerUsuarios(String sql) throws SQLException, CamposVaciosException, DniException, GmailException, TelefonoException {
         List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                String dni = rs.getString("dni");
                String gmail = rs.getString("gmail");
                String telefono = rs.getString("telefono");

                Usuario usuario = new Usuario(id, nombre, apellidos, dni, gmail, telefono);
                usuarios.add(usuario);
            }
        }
        return usuarios;
    }

    public void eliminarUsuario(int id) throws SQLException {
    String sql = "DELETE FROM usuarios WHERE id = ?";
    try (Connection conn = ConexionBD.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}


}
