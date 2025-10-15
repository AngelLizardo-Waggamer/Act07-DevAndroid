package aahl.appmispeliculas.models;

import java.io.Serializable;

public class Pelicula implements Serializable {

    private String nombre;
    private boolean yaFueVista;

    public Pelicula(String nombre, boolean yaFueVista) {
        this.nombre = nombre;
        this.yaFueVista = yaFueVista;
    }

    // nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // yaFueVista
    public boolean peliculaYaFueVista() {
        return yaFueVista;
    }

    public void setYaFueVista(boolean yaFueVista) {
        this.yaFueVista = yaFueVista;
    }
}
