package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

/**
 * Interfaz gráfica básica para ingresar y consultar entidades de Llanquihue Tour.
 */
public class VentanaPrincipal {

    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();

        while (true) {
            String menu = "=== LLANQUIHUE TOUR - GESTIÓN DINÁMICA ===\n"
                    + "1. Registrar Guía Turístico\n"
                    + "2. Registrar Vehículo\n"
                    + "3. Registrar Colaborador Externo\n"
                    + "4. Mostrar Reporte de Entidades\n"
                    + "5. Salir";

            String opcion = JOptionPane.showInputDialog(null, menu, "Llanquihue TourApp", JOptionPane.QUESTION_MESSAGE);

            if (opcion == null || opcion.trim().equals("5")) {
                JOptionPane.showMessageDialog(null, "Saliendo del sistema. ¡Buena jornada!");
                break;
            }

            switch (opcion.trim()) {
                case "1":
                    registrarGuia(gestor);
                    break;
                case "2":
                    registrarVehiculo(gestor);
                    break;
                case "3":
                    registrarColaborador(gestor);
                    break;
                case "4":
                    String reporte = gestor.generarReporteConDetalle();
                    JOptionPane.showMessageDialog(null, reporte, "Resumen de Entidades", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intenta nuevamente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private static void registrarGuia(GestorEntidades gestor) {
        String rut = JOptionPane.showInputDialog("RUT del Guía (ej. 18.456.789-2):");
        if (rut == null) return;

        String nombre = JOptionPane.showInputDialog("Nombre completo:");
        if (nombre == null) return;

        String idioma = JOptionPane.showInputDialog("Idioma principal:");
        if (idioma == null) return;

        int exp = leerEntero("Años de experiencia:", 1);
        gestor.agregarEntidad(new GuiaTuristico(rut.trim(), nombre.trim(), idioma.trim(), exp));
        JOptionPane.showMessageDialog(null, "Guía turístico registrado correctamente.");
    }

    private static void registrarVehiculo(GestorEntidades gestor) {
        String rut = JOptionPane.showInputDialog("RUT del responsable o registro operativo:");
        if (rut == null) return;

        String modelo = JOptionPane.showInputDialog("Modelo / Tipo de vehículo (ej. Sprinter 415):");
        if (modelo == null) return;

        String patente = JOptionPane.showInputDialog("Patente (ej. ABCD-12):");
        if (patente == null) return;

        int capacidad = leerEntero("Capacidad de pasajeros:", 4);
        gestor.agregarEntidad(new Vehiculo(rut.trim(), modelo.trim(), patente.trim().toUpperCase(), capacidad));
        JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");
    }

    private static void registrarColaborador(GestorEntidades gestor) {
        String rut = JOptionPane.showInputDialog("RUT del Colaborador Externo:");
        if (rut == null) return;

        String nombre = JOptionPane.showInputDialog("Nombre o razón social:");
        if (nombre == null) return;

        String especialidad = JOptionPane.showInputDialog("Especialidad (ej. Kayak, Fotografía, Gastronomía):");
        if (especialidad == null) return;

        double tarifa = leerDouble("Tarifa por hora ($):", 15000);
        gestor.agregarEntidad(new ColaboradorExterno(rut.trim(), nombre.trim(), especialidad.trim(), tarifa));
        JOptionPane.showMessageDialog(null, "Colaborador externo registrado correctamente.");
    }

    private static int leerEntero(String mensaje, int valorPorDefecto) {
        String entrada = JOptionPane.showInputDialog(mensaje);
        if (entrada == null || entrada.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return Integer.parseInt(entrada.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Número inválido, se asignará " + valorPorDefecto + ".");
            return valorPorDefecto;
        }
    }

    private static double leerDouble(String mensaje, double valorPorDefecto) {
        String entrada = JOptionPane.showInputDialog(mensaje);
        if (entrada == null || entrada.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return Double.parseDouble(entrada.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Monto inválido, se asignará " + valorPorDefecto + ".");
            return valorPorDefecto;
        }
    }
}