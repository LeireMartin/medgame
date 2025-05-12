package servicios;

import java.sql.SQLException;
import java.util.List;

import interfaces.IVideojuego;
import modelo.Videojuego;
import repositorios.VideojuegoRepo;

public class VideojuegoServicio implements IVideojuego {

    @Override
    public List<Videojuego> obtenerJuegos(String sql) throws SQLException {
        VideojuegoRepo vr = new VideojuegoRepo();
        return vr.obtenerJuegos(sql);
    }

    @Override
    public void insertarVideojuego(Videojuego v) throws SQLException {
        VideojuegoRepo vr = new VideojuegoRepo();
        vr.insertarVideojuego(v);
    }

    @Override
    public void eliminarVideojuego(int id) throws SQLException {
        VideojuegoRepo vr = new VideojuegoRepo();
        vr.eliminarVideojuego(id);
    }

}
