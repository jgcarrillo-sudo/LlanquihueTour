package model;

/**
 * Representa a un guía turístico de Llanquihue Tour.
 */
public class GuiaTuristico extends ElementoOperativo implements Registrable {
    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico() {
    }

    public GuiaTuristico(String rut, String nombre, String idioma, int aniosExperiencia) {
        super(rut, nombre);
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] RUT: " + rut
                + " | Nombre: " + nombre
                + " | Idioma: " + idioma
                + " | Exp.: " + aniosExperiencia + " años";
    }
}