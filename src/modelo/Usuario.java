package modelo;

import excepciones.CamposVaciosException;
import excepciones.DniException;
import excepciones.GmailException;
import excepciones.TelefonoException;

public class Usuario {

    private int id;
    private String nombre;
    private String apellidos;
    private String dni;
    private String gmail;
    private String telefono;

    public Usuario(int id, String nombre, String apellidos, String dni, String gmail, String telefono)
            throws CamposVaciosException, DniException, GmailException, TelefonoException {
        setId(id);
        setNombre(nombre);
        setApellidos(apellidos);
        setDni(dni);
        setGmail(gmail);
        setTelefono(telefono);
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
        if (nombre.length() == 0) {
            throw new CamposVaciosException("Error, el campo nombre está vacío.");
        }
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) throws CamposVaciosException {
        if (apellidos.length() == 0) {
            throw new CamposVaciosException("Error, el campo apellidos está vacío.");
        }
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) throws DniException {
        if (dni.length() != 9) {
        throw new DniException("Error, Dni incorrecto.");
    }
    this.dni = dni;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) throws CamposVaciosException, GmailException {
        if (gmail.length() == 0) {
            throw new CamposVaciosException("Error, el campo Gmail está vacío.");
        }
        if (gmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            this.gmail = gmail;
        } else {
            throw new GmailException("El gmail proporcionado no es válido.");
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws CamposVaciosException, TelefonoException {
        if (telefono.length() == 0) {
            throw new CamposVaciosException("El campo 'Teléfono' está vacío.");
        }
        if (telefono.matches("^[679]\\d{8}$")) {
            this.telefono = telefono;
        } else {
            throw new TelefonoException("El número de teléfono no es válido.");
        }

    }

    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", dni=" + dni + ", gmail="
                + gmail + ", telefono=" + telefono + "]";
    }

}
