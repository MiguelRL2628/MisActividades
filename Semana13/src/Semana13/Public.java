package Semana13;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Public {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Medicion> mediciones = new ArrayList<>();

    static String nombreSistema = "AgroAlerta";
    static String responsable = "Administrador";
    static double limiteAlto = 0;
    static double limiteModerado = 3;
    static boolean notificacionesActivas = true;

    static DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    static class Medicion {
        String zona;
        double temperatura;
        double humedad;
        LocalDateTime fecha;

        Medicion(String zona, double temperatura, double humedad) {
            this.zona = zona;
            this.temperatura = temperatura;
            this.humedad = humedad;
            this.fecha = LocalDateTime.now();
        }

        Medicion(String zona, double temperatura, double humedad, LocalDateTime fecha) {
            this.zona = zona;
            this.temperatura = temperatura;
            this.humedad = humedad;
            this.fecha = fecha;
        }
    }

    static final String ARCHIVO_DATOS = "datos_clima.txt";

    static void cargarDatos() {
        String[] rutas = {
            ARCHIVO_DATOS,
            "src/" + ARCHIVO_DATOS,
            "../" + ARCHIVO_DATOS,
            "../../" + ARCHIVO_DATOS
        };

        Path archivo = null;
        for (String ruta : rutas) {
            Path candidato = Paths.get(ruta);
            if (Files.isRegularFile(candidato)) {
                archivo = candidato;
                break;
            }
        }

        if (archivo == null) {
            System.out.println("No se encontró el archivo " + ARCHIVO_DATOS + ".");
            return;
        }

        int cargados = 0;

        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);

            for (int i = 1; i < lineas.size(); i++) {
                String linea = lineas.get(i).trim();

                if (linea.isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",");

                if (partes.length < 4) {
                    continue;
                }

                try {
                    String zona = partes[0].trim();
                    LocalDate dia = LocalDate.parse(partes[1].trim());
                    double temperatura = Double.parseDouble(partes[2].trim());
                    double humedad = Double.parseDouble(partes[3].trim());

                    if (zona.isEmpty() || humedad < 0 || humedad > 100) {
                        continue;
                    }

                    mediciones.add(new Medicion(zona, temperatura, humedad, dia.atStartOfDay()));
                    cargados++;
                } catch (RuntimeException e) {
                    continue;
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo " + ARCHIVO_DATOS + ".");
            return;
        }

        System.out.println("Datos cargados desde " + ARCHIVO_DATOS + ": " + cargados + " registros.");
    }

    public static void main(String[] args) {

        int opcion;

        cargarDatos();

        do {
            System.out.println("\n==================================");
            System.out.println("          " + nombreSistema);
            System.out.println("     SISTEMA DE ALERTA DE HELADAS");
            System.out.println("==================================");
            System.out.println("1. Inicio");
            System.out.println("2. Monitoreo climático");
            System.out.println("3. Alertas de heladas");
            System.out.println("4. Estadísticas");
            System.out.println("5. Historial");
            System.out.println("6. Configuración");
            System.out.println("0. Salir");
            System.out.println("==================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    inicio();
                    break;
                case 2:
                    monitoreo();
                    break;
                case 3:
                    alertas();
                    break;
                case 4:
                    estadisticas();
                    break;
                case 5:
                    historial();
                    break;
                case 6:
                    configuracion();
                    break;
                case 0:
                    System.out.println("\nGracias por utilizar " + nombreSistema);
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    static void inicio() {
        System.out.println("\n========== INICIO ==========");
        System.out.println("Sistema: " + nombreSistema);
        System.out.println("Responsable: " + responsable);
        System.out.println("Total de mediciones: " + mediciones.size());
        System.out.println("Notificaciones: "
                + (notificacionesActivas ? "Activadas" : "Desactivadas"));
        System.out.println("============================");
    }

    static void monitoreo() {

        System.out.println("\n====== MONITOREO CLIMÁTICO ======");

        String zona = leerTexto("Ingrese la zona o provincia: ");
        double temperatura = leerDouble("Ingrese la temperatura (°C): ");
        double humedad = leerDouble("Ingrese la humedad (%): ");

        if (humedad < 0 || humedad > 100) {
            System.out.println("La humedad debe estar entre 0 y 100.");
            return;
        }

        Medicion nueva = new Medicion(zona, temperatura, humedad);
        mediciones.add(nueva);

        System.out.println("\nMedición registrada correctamente.");
        mostrarMedicion(nueva);

        if (notificacionesActivas
                && !clasificarRiesgo(temperatura).equals("SIN ALERTA")) {
            System.out.println("\n¡NOTIFICACIÓN! Se detectó una situación de riesgo.");
        }
    }

    static String clasificarRiesgo(double temperatura) {

        if (temperatura <= limiteAlto) {
            return "RIESGO ALTO";
        } else if (temperatura <= limiteModerado) {
            return "RIESGO MODERADO";
        } else {
            return "SIN ALERTA";
        }
    }

    static String obtenerRecomendacion(double temperatura) {

        String riesgo = clasificarRiesgo(temperatura);

        switch (riesgo) {
            case "RIESGO ALTO":
                return "Aplicar medidas de protección inmediatamente.";
            case "RIESGO MODERADO":
                return "Mantener vigilancia y proteger los cultivos.";
            default:
                return "Continuar con el monitoreo preventivo.";
        }
    }

    static void mostrarMedicion(Medicion m) {

        System.out.println("----------------------------------");
        System.out.println("Zona: " + m.zona);
        System.out.println("Temperatura: " + m.temperatura + " °C");
        System.out.println("Humedad: " + m.humedad + " %");
        System.out.println("Fecha: " + m.fecha.format(formato));
        System.out.println("Riesgo: " + clasificarRiesgo(m.temperatura));
        System.out.println("Recomendación: "
                + obtenerRecomendacion(m.temperatura));
        System.out.println("----------------------------------");
    }

    static void alertas() {

        System.out.println("\n========== ALERTAS DE HELADAS ==========");

        int total = 0;

        for (Medicion m : mediciones) {
            if (!clasificarRiesgo(m.temperatura).equals("SIN ALERTA")) {
                mostrarMedicion(m);
                total++;
            }
        }

        if (total == 0) {
            System.out.println("No existen alertas registradas.");
        } else {
            System.out.println("Total de alertas: " + total);
        }
    }

    static void estadisticas() {

        System.out.println("\n========== ESTADÍSTICAS ==========");

        if (mediciones.isEmpty()) {
            System.out.println("No hay mediciones registradas.");
            return;
        }

        int alto = 0;
        int moderado = 0;
        int sinAlerta = 0;
        double suma = 0;

        for (Medicion m : mediciones) {

            suma += m.temperatura;

            String riesgo = clasificarRiesgo(m.temperatura);

            if (riesgo.equals("RIESGO ALTO")) {
                alto++;
            } else if (riesgo.equals("RIESGO MODERADO")) {
                moderado++;
            } else {
                sinAlerta++;
            }
        }

        double promedio = suma / mediciones.size();

        System.out.println("Total de mediciones: " + mediciones.size());
        System.out.println("Riesgo alto: " + alto);
        System.out.println("Riesgo moderado: " + moderado);
        System.out.println("Sin alerta: " + sinAlerta);
        System.out.printf("Temperatura promedio: %.2f °C%n", promedio);
    }

    static void historial() {

        System.out.println("\n========== HISTORIAL ==========");

        if (mediciones.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        for (int i = 0; i < mediciones.size(); i++) {
            System.out.println("\nRegistro N° " + (i + 1));
            mostrarMedicion(mediciones.get(i));
        }

        System.out.println("\n1. Eliminar un registro");
        System.out.println("0. Volver");

        int opcion = leerEntero("Seleccione: ");

        if (opcion == 1) {
            int numero = leerEntero("Ingrese el número del registro: ");

            if (numero >= 1 && numero <= mediciones.size()) {
                mediciones.remove(numero - 1);
                System.out.println("Registro eliminado correctamente.");
            } else {
                System.out.println("Número de registro no válido.");
            }
        }
    }

    static void configuracion() {

        int opcion;

        do {
            System.out.println("\n========== CONFIGURACIÓN ==========");
            System.out.println("1. Cambiar nombre del sistema");
            System.out.println("2. Cambiar responsable");
            System.out.println("3. Cambiar límite de riesgo alto");
            System.out.println("4. Cambiar límite de riesgo moderado");
            System.out.println("5. Activar/desactivar notificaciones");
            System.out.println("6. Restablecer configuración");
            System.out.println("0. Volver");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    nombreSistema = leerTexto("Nuevo nombre: ");
                    System.out.println("Nombre actualizado.");
                    break;

                case 2:
                    responsable = leerTexto("Nuevo responsable: ");
                    System.out.println("Responsable actualizado.");
                    break;

                case 3:
                    double nuevoAlto = leerDouble("Nuevo límite alto (°C): ");

                    if (nuevoAlto <= limiteModerado) {
                        limiteAlto = nuevoAlto;
                        System.out.println("Límite actualizado.");
                    } else {
                        System.out.println("El límite alto no puede superar al moderado.");
                    }
                    break;

                case 4:
                    double nuevoModerado =
                            leerDouble("Nuevo límite moderado (°C): ");

                    if (nuevoModerado >= limiteAlto) {
                        limiteModerado = nuevoModerado;
                        System.out.println("Límite actualizado.");
                    } else {
                        System.out.println("El límite moderado no puede ser menor al alto.");
                    }
                    break;

                case 5:
                    notificacionesActivas = !notificacionesActivas;
                    System.out.println("Notificaciones "
                            + (notificacionesActivas ? "activadas." : "desactivadas."));
                    break;

                case 6:
                    nombreSistema = "AgroAlerta";
                    responsable = "Administrador";
                    limiteAlto = 0;
                    limiteModerado = 3;
                    notificacionesActivas = true;
                    System.out.println("Configuración restablecida.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    static String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Este campo no puede estar vacío.");
            }
        } while (texto.isEmpty());

        return texto;
    }
}
