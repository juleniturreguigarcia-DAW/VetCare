package vetcare.model;

import java.time.LocalDate;

public final class Consulta {
    private final Mascota mascota;
    private final LocalDate fecha;
    private final String motivo;
    private final double importe;

    public Consulta(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        this.mascota = mascota;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public Mascota getMascota() { return mascota; }
    public LocalDate getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public double getImporte() { return importe; }

    @Override
    public String toString() {
        return String.format("%s | %s (%s) | %s | %.2f €",
                fecha, mascota.getNombre(), mascota.getChip(), motivo, importe);
    }
}
