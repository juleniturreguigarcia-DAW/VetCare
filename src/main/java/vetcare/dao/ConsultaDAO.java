package vetcare.dao;

import java.util.List;
import vetcare.model.Consulta;

public interface ConsultaDAO {
    void añadir(Consulta consulta);
    List<Consulta> listarTodas();
}
