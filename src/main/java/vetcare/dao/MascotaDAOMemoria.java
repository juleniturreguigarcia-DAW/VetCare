package vetcare.dao;

import java.util.ArrayList;
import java.util.List;
import vetcare.model.Mascota;

public class MascotaDAOMemoria implements MascotaDAO {
    private final List<Mascota> mascotas = new ArrayList<>();

    @Override
    public void añadir(Mascota mascota) {
        mascotas.add(mascota);
    }

    @Override
    public Mascota buscarPorChip(String chip) {
        for (Mascota mascota : mascotas) {
            if (mascota.getChip().equalsIgnoreCase(chip)) {
                return mascota;
            }
        }
        return null;
    }

    @Override
    public List<Mascota> listarTodas() {
        return new ArrayList<>(mascotas);
    }

    @Override
    public boolean actualizar(Mascota mascota) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i).getChip().equalsIgnoreCase(mascota.getChip())) {
                mascotas.set(i, mascota);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(String chip) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i).getChip().equalsIgnoreCase(chip)) {
                mascotas.remove(i);
                return true;
            }
        }
        return false;
    }
}
