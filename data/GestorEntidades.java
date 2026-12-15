package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

/**
 * Administra la colección dinámica de entidades registrables del sistema.
 */
public class GestorEntidades {
    private final ArrayList<Registrable> listaEntidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            listaEntidades.add(entidad);
        }
    }

    public ArrayList<Registrable> getLista() {
        return listaEntidades;
    }

    public String generarReporteConDetalle() {
        if (listaEntidades.isEmpty()) {
            return "No hay entidades registradas aún.";
        }

        StringBuilder sb = new StringBuilder("=== REPORTE OPERATIVO - LLANQUIHUE TOUR ===\n\n");

        for (Registrable r : listaEntidades) {
            String prefijo;

            if (r instanceof GuiaTuristico) {
                GuiaTuristico g = (GuiaTuristico) r;
                prefijo = g.getAniosExperiencia() >= 5
                        ? "-> [Guía Senior / Ruta Larga]: "
                        : "-> [Guía Operativo]: ";
            } else if (r instanceof Vehiculo) {
                Vehiculo v = (Vehiculo) r;
                prefijo = v.getCapacidadPasajeros() >= 12
                        ? "-> [Transporte Grupal]: "
                        : "-> [Transporte Reducido]: ";
            } else if (r instanceof ColaboradorExterno) {
                prefijo = "-> [Proveedor / Convenio Externo]: ";
            } else {
                prefijo = "-> [Entidad Registrada]: ";
            }

            String linea = prefijo + r.mostrarResumen();
            System.out.println(linea);
            sb.append(linea).append("\n");
        }

        return sb.toString();
    }

    public void listarEnConsola() {
        generarReporteConDetalle();
    }
}