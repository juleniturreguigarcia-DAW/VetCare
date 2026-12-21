package vetcare.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import vetcare.dao.ConsultaDAO;
import vetcare.dao.MascotaDAO;
import vetcare.model.Consulta;
import vetcare.model.EstadoMascota;
import vetcare.model.Mascota;
import vetcare.model.Propietario;


public class ClinicaController {
    private final MascotaDAO mascotaDAO;
    private final ConsultaDAO consultaDAO;


    public ClinicaController(MascotaDAO mascotaDAO, ConsultaDAO consultaDAO) {
        this.mascotaDAO = mascotaDAO;
        this.consultaDAO = consultaDAO;
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }

    public boolean registrarMascota(String chip, String nombre, LocalDate fechaNacimiento,
                                    Propietario propietario) {
        if (vacio(chip) || vacio(nombre) || propietario == null
                || vacio(propietario.getDni()) || vacio(propietario.getNombre())) {
            return false;
        }
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            return false;
        }
        if (mascotaDAO.buscarPorChip(chip) != null) {
            return false;
        }
        mascotaDAO.añadir(new Mascota(chip, nombre, fechaNacimiento,
                EstadoMascota.EN_ESPERA, propietario));
        return true;
    }

    public List<Mascota> listarMascotas() {
        return mascotaDAO.listarTodas();
    }

    public boolean cambiarEstado(String chip, EstadoMascota nuevo) {
        Mascota mascota = mascotaDAO.buscarPorChip(chip);
        if (mascota == null || nuevo == null || mascota.getEstado() == nuevo) {
            return false;
        }
        return mascotaDAO.actualizar(mascota.conEstado(nuevo));
    }

    public boolean eliminarMascota(String chip) {
        Mascota mascota = mascotaDAO.buscarPorChip(chip);
        if (mascota == null || mascota.getEstado() != EstadoMascota.ALTA_MEDICA) {
            return false;
        }
        return mascotaDAO.eliminar(chip);
    }

    public boolean registrarConsulta(String chip, LocalDate fecha, String motivo, double importe) {
        Mascota mascota = mascotaDAO.buscarPorChip(chip);
        if (mascota == null || mascota.getEstado() == EstadoMascota.ALTA_MEDICA) {
            return false;
        }
        if (fecha == null || fecha.isAfter(LocalDate.now())
                || fecha.isBefore(mascota.getFechaNacimiento())) {
            return false;
        }
        if (vacio(motivo) || !Double.isFinite(importe) || importe < 0) {
            return false;
        }
        consultaDAO.añadir(new Consulta(mascota, fecha, motivo, importe));
        return true;
    }

    public List<Consulta> consultasDeMascota(String chip) {
        List<Consulta> resultado = new ArrayList<>();
        for (Consulta consulta : consultaDAO.listarTodas()) {
            if (consulta.getMascota().getChip().equalsIgnoreCase(chip)) {
                resultado.add(consulta);
            }
        }
        return resultado;
    }

    public List<Consulta> consultasPorEstado(EstadoMascota estado) {
        List<Consulta> resultado = new ArrayList<>();
        for (Consulta consulta : consultaDAO.listarTodas()) {
            Mascota actual = mascotaDAO.buscarPorChip(consulta.getMascota().getChip());
            if (actual != null && actual.getEstado() == estado) {
                resultado.add(consulta);
            }
        }
        return resultado;
    }

    public List<Consulta> consultasUltimoMes() {
        LocalDate hoy = LocalDate.now();
        LocalDate desde = hoy.minusDays(29);
        List<Consulta> resultado = new ArrayList<>();
        for (Consulta consulta : consultaDAO.listarTodas()) {
            if (!consulta.getFecha().isBefore(desde) && !consulta.getFecha().isAfter(hoy)) {
                resultado.add(consulta);
            }
        }
        return resultado;
    }

    public double facturacionTotal() {
        return sumar(consultaDAO.listarTodas());
    }

    public double importeUltimoMes() {
        return sumar(consultasUltimoMes());
    }

    private double sumar(List<Consulta> consultas) {
        double total = 0;
        for (Consulta consulta : consultas) {
            total += consulta.getImporte();
        }
        return total;
    }
}
