package servicios;

import java.sql.SQLException;
import java.util.List;

import excepciones.CamposVaciosException;
import excepciones.DniException;
import excepciones.GmailException;
import excepciones.TelefonoException;
import interfaces.IUsuario;
import modelo.Usuario;
import repositorios.UsuarioRepo;

public class UsuarioServicio implements IUsuario {

    @Override
    public List<Usuario> obtenerUsuarios(String sql)
            throws SQLException, CamposVaciosException, DniException, GmailException, TelefonoException {
        UsuarioRepo ur = new UsuarioRepo();
        return ur.obtenerUsuarios(sql);
    }

    @Override
    public void eliminarUsuario(int id) throws SQLException {
        UsuarioRepo ur = new UsuarioRepo();
        ur.eliminarUsuario(id);
    }

}
