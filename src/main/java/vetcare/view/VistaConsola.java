package vetcare.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Scanner;
import vetcare.controller.ClinicaController;
import vetcare.model.Consulta;
import vetcare.model.EstadoMascota;
import vetcare.model.Mascota;
import vetcare.model.Propietario;

public class VistaConsola {
    private final ClinicaController controlador;
    private final Scanner scanner;

    public VistaConsola(ClinicaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.print("""

                    =========== VetCare ===========
                    1. Registrar mascota
                    2. Ver mascotas
                    3. Cambiar estado
                    4. Eliminar mascota
                    5. Registrar consulta
                    6. Consultas de una mascota
                    7. Consultas por estado
                    8. Facturación total
                    9. Consultas del último mes
                    0. Salir
                    """);
            opcion = leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> registrarMascota();
                case 2 -> verMascotas();
                case 3 -> cambiarEstado();
                case 4 -> eliminarMascota();
                case 5 -> registrarConsulta();
                case 6 -> mostrarConsultas(controlador.consultasDeMascota(leerTexto("Chip: ")));
                case 7 -> mostrarConsultas(controlador.consultasPorEstado(leerEstado()));
                case 8 -> System.out.printf("Facturación total: %.2f €%n", controlador.facturacionTotal());
                case 9 -> ultimoMes();
                case 0 -> System.out.println("Hasta pronto");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private void registrarMascota() {
        String chip = leerTexto("Chip                     : ");
        String nombre = leerTexto("Nombre                   : ");
        LocalDate nacimiento = leerFecha("Nacimiento (dd/mm/aaaa)  : ");
        Propietario propietario = new Propietario(
                leerTexto("DNI del propietario      : "),
                leerTexto("Nombre del propietario   : "),
                leerTexto("Teléfono del propietario : "));
        mostrarResultado(controlador.registrarMascota(chip, nombre, nacimiento, propietario),
                "El chip no puede estar repetido ni la fecha ser futura.");
    }

    private void verMascotas() {
        List<Mascota> mascotas = controlador.listarMascotas();
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas");
        }
        for (Mascota mascota : mascotas) {
            System.out.println(mascota);
        }
    }

    private void cambiarEstado() {
        verMascotas();
        String chip = leerTexto("Chip: ");
        mostrarResultado(controlador.cambiarEstado(chip, leerEstado()),
                "La mascota debe existir y el estado ser distinto del actual.");
    }

    private void eliminarMascota() {
        verMascotas();
        mostrarResultado(controlador.eliminarMascota(leerTexto("Chip: ")),
                "La mascota debe existir y estar en ALTA_MEDICA.");
    }

    private void registrarConsulta() {
        verMascotas();
        String chip = leerTexto("Chip                : ");
        LocalDate fecha = leerFecha("Fecha (dd/mm/aaaa)  : ");
        String motivo = leerTexto("Motivo              : ");
        double importe = leerDecimal("Importe             : ");
        mostrarResultado(controlador.registrarConsulta(chip, fecha, motivo, importe),
                "La mascota debe existir y no estar de alta; la fecha no puede ser futura "
                        + "ni anterior al nacimiento; el importe no puede ser negativo.");
    }

    private void ultimoMes() {
        mostrarConsultas(controlador.consultasUltimoMes());
        System.out.printf("Total últimos 30 días: %.2f €%n", controlador.importeUltimoMes());
    }

    private void mostrarConsultas(List<Consulta> consultas) {
        if (consultas.isEmpty()) {
            System.out.println("No hay consultas");
        }
        for (Consulta consulta : consultas) {
            System.out.println(consulta);
        }
    }

    private void mostrarResultado(boolean correcto, String ayuda) {
        System.out.println(correcto ? "Hecho" : "No se ha podido. " + ayuda);
    }

    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Debe ser un número entero.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Debe ser un número.");
            }
        }
    }

    private LocalDate leerFecha(String mensaje) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("d/M/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        while (true) {
            try {
                return LocalDate.parse(leerTexto(mensaje), formato);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa dd/mm/aaaa.");
            }
        }
    }

    private EstadoMascota leerEstado() {
        EstadoMascota[] estados = EstadoMascota.values();
        for (int i = 0; i < estados.length; i++) {
            System.out.println((i + 1) + ". " + estados[i]);
        }
        int numero = leerEntero("Estado: ");
        while (numero < 1 || numero > estados.length) {
            numero = leerEntero("Estado no válido. Estado: ");
        }
        return estados[numero - 1];
    }
}
