package modelo;

import excepciones.NotaException;

public class Nota {

    private int idUsuario;
    private int idVideojuego;
    private double nota;

    public Nota(int idUsuario, int idVideojuego, double nota) throws NotaException {
        setIdUsuario(idUsuario);
        setIdVideojuego(idVideojuego);
        setNota(nota);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) throws NotaException {
        if (nota < 0 || nota > 10) {
            throw new NotaException("La nota debe estar entre 0 y 10.");
        }
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Nota [Usuario=" + idUsuario + ", Videojuego=" + idVideojuego + ", Nota=" + nota + "]";
    }
}
