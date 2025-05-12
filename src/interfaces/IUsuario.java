package interfaces;

import java.sql.SQLException;
import java.util.List;

import excepciones.CamposVaciosException;
import excepciones.DniException;
import excepciones.GmailException;
import excepciones.TelefonoException;
import modelo.Usuario;

public interface IUsuario {

    List<Usuario> obtenerUsuarios(String sql) throws SQLException, CamposVaciosException, DniException, GmailException, TelefonoException;

    void eliminarUsuario(int id) throws SQLException;


}
