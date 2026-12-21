package vetcare.app;

import java.time.LocalDate;
import java.util.Scanner;
import vetcare.controller.ClinicaController;
import vetcare.dao.ConsultaDAO;
import vetcare.dao.ConsultaDAOMemoria;
import vetcare.dao.MascotaDAO;
import vetcare.dao.MascotaDAOMemoria;
import vetcare.model.Propietario;
import vetcare.view.VistaConsola;


public class Main {
    public static void main(String[] args) {
        MascotaDAO mascotaDAO = new MascotaDAOMemoria();
        ConsultaDAO consultaDAO = new ConsultaDAOMemoria();
        ClinicaController controlador = new ClinicaController(mascotaDAO, consultaDAO);
        cargarDatosDeEjemplo(controlador);
        new VistaConsola(controlador, new Scanner(System.in)).iniciar();
    }

    private static void cargarDatosDeEjemplo(ClinicaController c) {
        c.registrarMascota("C1", "Toby", LocalDate.of(2020, 3, 10),
                new Propietario("11111111A", "Ane", "600111111"));
        c.registrarMascota("C2", "Misi", LocalDate.of(2022, 7, 1),
                new Propietario("22222222B", "Jon", "600222222"));
        c.registrarConsulta("C1", LocalDate.now().minusDays(45), "Vacuna", 30);
        c.registrarConsulta("C2", LocalDate.now().minusDays(5), "Revisión", 25.50);
    }
}
