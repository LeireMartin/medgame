package modelo;

import excepciones.CamposVaciosException;
import excepciones.YearException;

public class Videojuego {

    private int id;
    private String nombre;
    private String genero;
    private int ano_pub;
    private double notaMedia;
    
    public Videojuego(int id, String nombre, String genero, int ano_pub, double notaMedia) throws CamposVaciosException, YearException {
        setId(id);
        setNombre(nombre);
        setGenero(genero);
        setAno_pub(ano_pub);
        setNotaMedia(notaMedia);
    }

    

    public Videojuego(int id, String nombre, String genero, int ano_pub) throws CamposVaciosException, YearException {
        setId(id);
        setNombre(nombre);
        setGenero(genero);
        setAno_pub(ano_pub);
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws CamposVaciosException {
        if (nombre.trim().isEmpty()) {
            throw new CamposVaciosException("Error, el campo 'Nombre' está vacío.");
        }
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) throws CamposVaciosException {
        if (genero.trim().isEmpty()) {
            throw new CamposVaciosException("Error, el campo 'Género' está vacío.");
        }
        this.genero = genero;
    }

    public int getAno_pub() {
        return ano_pub;
    }

    public void setAno_pub(int ano_pub) throws YearException {
        if (ano_pub < 1950 || ano_pub > 2025) {
            throw new YearException("El año de lanzamiento no es válido.");
        }
        this.ano_pub = ano_pub;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public void setNotaMedia(double notaMedia) {
        this.notaMedia = notaMedia;
    }

    @Override
    public String toString() {
        return "Videojuego [id=" + id + ", nombre=" + nombre + ", genero=" + genero + ", ano_pub=" + ano_pub
                + ", notaMedia=" + notaMedia + "]";
    }

}
