package model;

/**
 * Representa un vehículo asignado a rutas y traslados de la agencia.
 */
public class Vehiculo extends ElementoOperativo implements Registrable {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo() {
    }

    public Vehiculo(String rut, String nombre, String patente, int capacidadPasajeros) {
        super(rut, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() {
        return patente;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] RUT Resp./Reg.: " + rut
                + " | Unidad/Modelo: " + nombre
                + " | Patente: " + patente
                + " | Capacidad: " + capacidadPasajeros + " pax";
    }
}