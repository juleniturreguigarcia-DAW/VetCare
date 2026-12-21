package vetcare.dao;

import java.util.List;
import vetcare.model.Mascota;

public interface MascotaDAO {
    void añadir(Mascota mascota);
    Mascota buscarPorChip(String chip);
    List<Mascota> listarTodas();
    boolean actualizar(Mascota mascota);
    boolean eliminar(String chip);
}
