package vetcare.model;

import java.time.LocalDate;

public final class Mascota {
    private final String chip;
    private final String nombre;
    private final LocalDate fechaNacimiento;
    private final EstadoMascota estado;
    private final Propietario propietario;

    public Mascota(String chip, String nombre, LocalDate fechaNacimiento,
                   EstadoMascota estado, Propietario propietario) {
        this.chip = chip;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.estado = estado;
        this.propietario = propietario;
    }

    public Mascota conEstado(EstadoMascota nuevoEstado) {
        return new Mascota(chip, nombre, fechaNacimiento, nuevoEstado, propietario);
    }

    public String getChip() { return chip; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public EstadoMascota getEstado() { return estado; }
    public Propietario getPropietario() { return propietario; }

    @Override
    public String toString() {
        return chip + " | " + nombre + " | " + fechaNacimiento + " | " + estado + " | " + propietario;
    }
}
