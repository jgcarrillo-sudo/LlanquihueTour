package model;

/**
 * Representa a un proveedor o colaborador externo vinculado a la operación.
 */
public class ColaboradorExterno extends ElementoOperativo implements Registrable {
    private String especialidad;
    private double tarifaHora;

    public ColaboradorExterno() {
    }

    public ColaboradorExterno(String rut, String nombre, String especialidad, double tarifaHora) {
        super(rut, nombre);
        this.especialidad = especialidad;
        this.tarifaHora = tarifaHora;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] RUT: " + rut
                + " | Nombre: " + nombre
                + " | Especialidad: " + especialidad
                + " | Tarifa/h: $" + String.format("%,.0f", tarifaHora);
    }
}