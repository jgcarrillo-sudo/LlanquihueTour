# LlanquihueTour
Sistema orientado a objetos desarrollado en Java para la agencia de turismo **Llanquihue Tour**, enfocado en la gestión dinámica de entidades operativas mediante interfaces, herencia, polimorfismo con `instanceof` y una interfaz gráfica básica con `JOptionPane`.


# Llanquihue TourApp — Actividad Sumativa Semana 8

Sistema orientado a objetos desarrollado en Java para la agencia de turismo **Llanquihue Tour**, enfocado en la gestión dinámica de entidades operativas mediante interfaces, herencia, polimorfismo con `instanceof` y una interfaz gráfica básica con `JOptionPane`.

## Descripción del sistema actualizado
El proyecto evoluciona desde una estructura estática hacia una arquitectura modular en tres paquetes (`model`, `data` y `ui`), permitiendo registrar y consultar distintas entidades operativas de la agencia (guías turísticos, vehículos y colaboradores externos) desde una colección común y aplicar lógica diferenciada según su tipo en tiempo de ejecución.

## Estructura de paquetes y clases

- **`model`**
  - `Registrable.java`: Interfaz que define el contrato común (`String mostrarResumen()`) para las entidades gestionables.
  - `ElementoOperativo.java`: Clase abstracta base con los atributos comunes `rut` y `nombre`, constructores y métodos de acceso (`getters`/`setters`).
  - `GuiaTuristico.java`: Subclase de `ElementoOperativo` que implementa `Registrable`, agregando `idioma` y `aniosExperiencia`.
  - `Vehiculo.java`: Subclase de `ElementoOperativo` que implementa `Registrable`, agregando `patente` y `capacidadPasajeros`.
  - `ColaboradorExterno.java`: Subclase de `ElementoOperativo` que implementa `Registrable`, agregando `especialidad` y `tarifaHora`.
- **`data`**
  - `GestorEntidades.java`: Administra una colección `ArrayList<Registrable>`, recorre los elementos con un bucle `for-each`, aplica `instanceof` para clasificar y personalizar la salida según el tipo de entidad, y genera el reporte tanto para consola como para la interfaz gráfica.
- **`ui`**
  - `VentanaPrincipal.java`: Clase principal (`main`) que entrega el menú interactivo mediante `JOptionPane` para registrar entidades y visualizar el resumen completo.

## Instrucciones para ejecutar el programa

1. Clona o descarga el repositorio desde GitHub.
2. Abre el proyecto en tu IDE Java (por ejemplo, **IntelliJ IDEA** o **Apache NetBeans**) asegurando que el JDK esté configurado.
3. Verifica que los archivos estén distribuidos en los paquetes `model`, `data` y `ui`.
4. Ejecuta el método `main` de la clase `ui.VentanaPrincipal`.
5. Utiliza el menú interactivo en pantalla para registrar entidades (Guía Turístico, Vehículo o Colaborador Externo) y seleccionar la opción de mostrar reporte.
