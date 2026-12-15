package model;

/**
 * Clase abstracta base para los elementos operativos registrados en la agencia.
 */
public abstract class ElementoOperativo {
    protected String rut;
    protected String nombre;

    public ElementoOperativo() {
    }

    public ElementoOperativo(String rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}