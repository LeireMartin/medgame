package interfaces;

import java.sql.SQLException;
import java.util.List;

import modelo.Videojuego;

public interface IVideojuego {

    List<Videojuego> obtenerJuegos(String sql) throws SQLException;

    void insertarVideojuego(Videojuego v) throws SQLException;

    void eliminarVideojuego(int id) throws SQLException;


}
